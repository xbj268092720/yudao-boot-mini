$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $PSScriptRoot
$failures = New-Object System.Collections.Generic.List[string]

function Assert-FileExists {
    param(
        [string]$Path,
        [string]$Label
    )

    if (-not (Test-Path $Path)) {
        $failures.Add("Missing file: $Label => $Path")
        return $false
    }

    return $true
}

function Assert-AsmdefReferences {
    param(
        [string]$Path,
        [string[]]$ExpectedReferences
    )

    if (-not (Test-Path $Path)) {
        $failures.Add("Missing asmdef: $Path")
        return
    }

    $asmdef = Get-Content $Path -Raw | ConvertFrom-Json
    $actual = @($asmdef.references)
    foreach ($reference in $ExpectedReferences) {
        if ($actual -notcontains $reference) {
            $failures.Add("Asmdef reference missing: $($asmdef.name) should reference $reference")
        }
    }
}

function Assert-JsonProperty {
    param(
        [object]$Object,
        [string]$PropertyPath,
        [string]$Label
    )

    $current = $Object
    foreach ($segment in $PropertyPath.Split('.')) {
        if ($null -eq $current) {
            $failures.Add("Missing json field: $Label => $PropertyPath")
            return
        }

        $member = $current.PSObject.Properties[$segment]
        if ($null -eq $member) {
            $failures.Add("Missing json field: $Label => $PropertyPath")
            return
        }

        $current = $member.Value
    }
}

function Assert-FileContains {
    param(
        [string]$Path,
        [string]$Pattern,
        [string]$Label
    )

    if (-not (Test-Path $Path)) {
        $failures.Add("Missing file for content check: $Label => $Path")
        return
    }

    $content = Get-Content $Path -Raw
    if ($content -notmatch [regex]::Escape($Pattern)) {
        $failures.Add("Missing content marker: $Label => $Pattern")
    }
}

Write-Host "Virtual Social Unity preflight check"
Write-Host "Project root: $projectRoot"

$requiredFiles = @(
    @{ Path = (Join-Path $projectRoot "README.md"); Label = "project README" },
    @{ Path = (Join-Path $projectRoot "prototype\index.html"); Label = "browser prototype html" },
    @{ Path = (Join-Path $projectRoot "prototype\app.js"); Label = "browser prototype script" },
    @{ Path = (Join-Path $projectRoot "prototype\styles.css"); Label = "browser prototype style" },
    @{ Path = (Join-Path $projectRoot "prototype\data\home-shell.json"); Label = "browser merged mock data" },
    @{ Path = (Join-Path $projectRoot "prototype\data\login-chain.json"); Label = "browser login chain data" },
    @{ Path = (Join-Path $projectRoot "prototype\serve-prototype.ps1"); Label = "browser preview server" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Config\app-bootstrap.json"); Label = "Unity bootstrap config" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Mock\home-shell.json"); Label = "Unity home shell mock data" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\UI\UXML\AppShell.uxml"); Label = "Unity UXML shell" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\UI\USS\AppShell.uss"); Label = "Unity USS shell" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\App\AppRuntimePresentationSnapshot.cs"); Label = "Unity runtime presentation snapshot" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\App\AppRuntimePresentationAssembler.cs"); Label = "Unity runtime presentation assembler" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\UI\PrototypeScreenPresentationSnapshot.cs"); Label = "Unity screen presentation snapshot" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\UI\PrototypeScreenPresentationAssembler.cs"); Label = "Unity screen presentation assembler" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\UI\PrototypeUiController.cs"); Label = "Unity UI controller" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Prototype\PrototypeLoginShellCoordinator.cs"); Label = "Unity login shell coordinator" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Prototype\PrototypeHomeShellCoordinator.cs"); Label = "Unity home shell coordinator" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Prototype\PrototypeLoginResult.cs"); Label = "Unity login result model" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Prototype\PrototypeShellSnapshotAssembler.cs"); Label = "Unity shell snapshot assembler" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Mock\login-chain.json"); Label = "Unity login chain mock data" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Bridge\AuthBridgeFacade.cs"); Label = "Unity auth bridge facade" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Bridge\NativeBridgeCallbacks.cs"); Label = "Unity callback bus" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Editor\BootstrapSceneGenerator.cs"); Label = "Unity bootstrap generator" },
    @{ Path = (Join-Path $projectRoot "unity-client\Assets\Scripts\Editor\BootstrapSceneValidator.cs"); Label = "Unity bootstrap validator" },
    @{ Path = (Join-Path $projectRoot "docs\12-editor-hookup-checklist.md"); Label = "Unity editor checklist" },
    @{ Path = (Join-Path $projectRoot "docs\19-unity-assembly-dependency-map.md"); Label = "Unity assembly map" },
    @{ Path = (Join-Path $projectRoot "docs\22-unity-landing-architecture.md"); Label = "Unity landing architecture" },
    @{ Path = (Join-Path $projectRoot "docs\23-unity-ui-state-boundary.md"); Label = "Unity UI state boundary" },
    @{ Path = (Join-Path $projectRoot "backend-integration\phase1-api-detail.md"); Label = "backend api detail" },
    @{ Path = (Join-Path $projectRoot "backend-integration\phase1-yudao-template.md"); Label = "backend yudao template" },
    @{ Path = (Join-Path $projectRoot "android-bridge\bridge-auth\src\main\java\com\virtualsocial\bridge\auth\AuthBridgeService.kt"); Label = "android auth bridge service" },
    @{ Path = (Join-Path $projectRoot "android-bridge\bridge-auth\src\main\java\com\virtualsocial\bridge\auth\AuthLoginOneKeyPayloads.kt"); Label = "android auth payload models" },
    @{ Path = (Join-Path $projectRoot "android-bridge\bridge-core\src\main\java\com\virtualsocial\bridge\core\MockBridgeHostUsage.kt"); Label = "android mock host usage" },
    @{ Path = (Join-Path $projectRoot "contracts\phase1-auth-login-onekey-unity-request.json"); Label = "unity request contract sample" },
    @{ Path = (Join-Path $projectRoot "contracts\phase1-auth-login-onekey-android-callback.json"); Label = "android callback contract sample" },
    @{ Path = (Join-Path $projectRoot "contracts\phase1-auth-login-exchange-request.json"); Label = "backend exchange contract sample" },
    @{ Path = (Join-Path $projectRoot "contracts\phase1-auth-login-exchange-success-response.json"); Label = "backend exchange success response sample" },
    @{ Path = (Join-Path $projectRoot "docs\21-phase1-status-checklist.md"); Label = "phase-1 status checklist" }
)

foreach ($item in $requiredFiles) {
    [void](Assert-FileExists -Path $item.Path -Label $item.Label)
}

Assert-AsmdefReferences -Path (Join-Path $projectRoot "unity-client\Assets\Scripts\VirtualSocialUnity.Auth.asmdef") -ExpectedReferences @(
    "VirtualSocialUnity.Bridge",
    "VirtualSocialUnity.Foundation",
    "VirtualSocialUnity.Navigation"
)

Assert-AsmdefReferences -Path (Join-Path $projectRoot "unity-client\Assets\Scripts\VirtualSocialUnity.Prototype.asmdef") -ExpectedReferences @(
    "VirtualSocialUnity.Auth",
    "VirtualSocialUnity.Home",
    "VirtualSocialUnity.Navigation"
)

Assert-AsmdefReferences -Path (Join-Path $projectRoot "unity-client\Assets\Scripts\VirtualSocialUnity.App.asmdef") -ExpectedReferences @(
    "VirtualSocialUnity.Auth",
    "VirtualSocialUnity.Bridge",
    "VirtualSocialUnity.Foundation",
    "VirtualSocialUnity.Home",
    "VirtualSocialUnity.Navigation",
    "VirtualSocialUnity.Network",
    "VirtualSocialUnity.Prototype"
)

Assert-AsmdefReferences -Path (Join-Path $projectRoot "unity-client\Assets\Scripts\VirtualSocialUnity.UI.asmdef") -ExpectedReferences @(
    "VirtualSocialUnity.App",
    "VirtualSocialUnity.Auth",
    "VirtualSocialUnity.Foundation",
    "VirtualSocialUnity.Home",
    "VirtualSocialUnity.Navigation",
    "VirtualSocialUnity.Network",
    "VirtualSocialUnity.Prototype"
)

Assert-AsmdefReferences -Path (Join-Path $projectRoot "unity-client\Assets\Scripts\Editor\VirtualSocialUnity.Editor.asmdef") -ExpectedReferences @(
    "VirtualSocialUnity.UI",
    "VirtualSocialUnity.Bridge"
)

$homeShellPath = Join-Path $projectRoot "prototype\data\home-shell.json"
if (Test-Path $homeShellPath) {
    $homeShell = Get-Content $homeShellPath -Raw | ConvertFrom-Json
    Assert-JsonProperty -Object $homeShell -PropertyPath "bootstrapPing.data.serverTime" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "bootstrapContext.environmentName" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "bootstrapContext.apiBaseUrl" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "runtimePipeline.entryPolicy" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "runtimePipeline.firstRemoteCall" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "requestBlueprints" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "diagnostics.sessionState" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "diagnostics.networkHeaderPreview" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "dashboard.onlineFriends" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "loginExchange.data.accessToken" -Label "prototype home-shell"
    Assert-JsonProperty -Object $homeShell -PropertyPath "profile.roomsJoined" -Label "prototype home-shell"

    if (@($homeShell.feed).Count -lt 1) {
        $failures.Add("prototype home-shell should contain at least one feed item")
    }
    if (@($homeShell.messages).Count -lt 1) {
        $failures.Add("prototype home-shell should contain at least one message item")
    }
    if (@($homeShell.rooms).Count -lt 1) {
        $failures.Add("prototype home-shell should contain at least one room item")
    }
}

$loginChainPath = Join-Path $projectRoot "prototype\data\login-chain.json"
if (Test-Path $loginChainPath) {
    $loginChain = Get-Content $loginChainPath -Raw | ConvertFrom-Json
    Assert-JsonProperty -Object $loginChain -PropertyPath "unityRequest.method" -Label "prototype login-chain"
    Assert-JsonProperty -Object $loginChain -PropertyPath "androidCallback.payload.sdkCode" -Label "prototype login-chain"
    Assert-JsonProperty -Object $loginChain -PropertyPath "backendExchangeRequest.deviceId" -Label "prototype login-chain"
    Assert-JsonProperty -Object $loginChain -PropertyPath "backendExchangeSuccess.data.accessToken" -Label "prototype login-chain"
}

$authResultOldPath = Join-Path $projectRoot "unity-client\Assets\Scripts\Auth\AuthNativeLoginResult.cs"
if (Test-Path $authResultOldPath) {
    $failures.Add("AuthNativeLoginResult.cs should not remain under Assets\\Scripts\\Auth")
}

$unityUxmlPath = Join-Path $projectRoot "unity-client\Assets\UI\UXML\AppShell.uxml"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="login-submit-button"' -Label "Unity UXML login submit button"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="login-native-button"' -Label "Unity UXML native login button"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="home-logout-button"' -Label "Unity UXML logout button"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="tab-home-panel"' -Label "Unity UXML home tab panel"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="tab-profile-panel"' -Label "Unity UXML profile tab panel"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="login-chain-list"' -Label "Unity UXML login chain container"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="bootstrap-environment"' -Label "Unity UXML bootstrap environment label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="runtime-entry-policy"' -Label "Unity UXML runtime pipeline label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="request-blueprint-1-name"' -Label "Unity UXML request blueprint label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="diagnostics-session-state"' -Label "Unity UXML runtime diagnostics label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="action-native-login-button"' -Label "Unity UXML quick action button"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="action-summary"' -Label "Unity UXML action summary label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="message-title-1"' -Label "Unity UXML message label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="room-name-1"' -Label "Unity UXML room label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="profile-rooms-joined"' -Label "Unity UXML profile stat label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="summary-bridge-status"' -Label "Unity UXML summary bridge status label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="bootstrap-server-time"' -Label "Unity UXML bootstrap server time label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="bootstrap-resource-ping"' -Label "Unity UXML bootstrap resource overview label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="login-hero-title"' -Label "Unity UXML login title label"
Assert-FileContains -Path $unityUxmlPath -Pattern 'name="login-entry-hint"' -Label "Unity UXML login entry hint label"

$prototypeHtmlPath = Join-Path $projectRoot "prototype\index.html"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="login-button"' -Label "prototype login button"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="login-native-button"' -Label "prototype native login button"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="logout-button"' -Label "prototype logout button"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'data-tab="messages"' -Label "prototype messages tab"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'data-panel="profile"' -Label "prototype profile panel"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="contract-chain"' -Label "prototype contract chain container"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'class="status-bar"' -Label "prototype mobile status bar"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="bootstrap-environment-web"' -Label "prototype bootstrap context block"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="runtime-entry-web"' -Label "prototype runtime pipeline block"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="request-blueprint-1-web"' -Label "prototype request blueprint block"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="diagnostics-session-web"' -Label "prototype diagnostics block"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="action-native-login-button"' -Label "prototype quick action button"
Assert-FileContains -Path $prototypeHtmlPath -Pattern 'id="action-summary"' -Label "prototype action summary block"

$bootstrapValidatorPath = Join-Path $projectRoot "unity-client\Assets\Scripts\Editor\BootstrapSceneValidator.cs"
Assert-FileContains -Path $bootstrapValidatorPath -Pattern 'Virtual Social/Generate And Open Bootstrap Scene' -Label "Unity bootstrap validator generate menu"
Assert-FileContains -Path $bootstrapValidatorPath -Pattern 'Virtual Social/Validate Bootstrap Scene' -Label "Unity bootstrap validator validate menu"

$androidAuthServicePath = Join-Path $projectRoot "android-bridge\bridge-auth\src\main\java\com\virtualsocial\bridge\auth\AuthBridgeService.kt"
Assert-FileContains -Path $androidAuthServicePath -Pattern '"mock-one-key"' -Label "android auth service channel"
Assert-FileContains -Path $androidAuthServicePath -Pattern '"mock-sdk-auth-code"' -Label "android auth service sdkCode"
Assert-FileContains -Path $androidAuthServicePath -Pattern '"mock-android-id"' -Label "android auth service deviceId"

$androidHostUsagePath = Join-Path $projectRoot "android-bridge\bridge-core\src\main\java\com\virtualsocial\bridge\core\MockBridgeHostUsage.kt"
Assert-FileContains -Path $androidHostUsagePath -Pattern 'method = "auth.login.oneKey"' -Label "android host usage method"
Assert-FileContains -Path $androidHostUsagePath -Pattern '"traceSource":"unity-client"' -Label "android host usage traceSource"

$backendApiDetailPath = Join-Path $projectRoot "backend-integration\phase1-api-detail.md"
Assert-FileContains -Path $backendApiDetailPath -Pattern '"channel": "mock-one-key"' -Label "backend api detail channel"
Assert-FileContains -Path $backendApiDetailPath -Pattern '"sdkCode": "mock-sdk-auth-code"' -Label "backend api detail sdkCode"
Assert-FileContains -Path $backendApiDetailPath -Pattern '"deviceId": "mock-android-id"' -Label "backend api detail deviceId"

$unityRequestContractPath = Join-Path $projectRoot "contracts\phase1-auth-login-onekey-unity-request.json"
$unityRequestContract = Get-Content $unityRequestContractPath -Raw | ConvertFrom-Json
Assert-JsonProperty -Object $unityRequestContract -PropertyPath "requestId" -Label "unity request contract"
Assert-JsonProperty -Object $unityRequestContract -PropertyPath "payload.traceSource" -Label "unity request contract"

$androidCallbackContractPath = Join-Path $projectRoot "contracts\phase1-auth-login-onekey-android-callback.json"
$androidCallbackContract = Get-Content $androidCallbackContractPath -Raw | ConvertFrom-Json
Assert-JsonProperty -Object $androidCallbackContract -PropertyPath "payload.channel" -Label "android callback contract"
Assert-JsonProperty -Object $androidCallbackContract -PropertyPath "payload.sdkCode" -Label "android callback contract"
Assert-JsonProperty -Object $androidCallbackContract -PropertyPath "payload.deviceId" -Label "android callback contract"

$backendExchangeContractPath = Join-Path $projectRoot "contracts\phase1-auth-login-exchange-request.json"
$backendExchangeContract = Get-Content $backendExchangeContractPath -Raw | ConvertFrom-Json
Assert-JsonProperty -Object $backendExchangeContract -PropertyPath "channel" -Label "backend exchange contract"
Assert-JsonProperty -Object $backendExchangeContract -PropertyPath "sdkCode" -Label "backend exchange contract"
Assert-JsonProperty -Object $backendExchangeContract -PropertyPath "deviceId" -Label "backend exchange contract"

$backendExchangeSuccessPath = Join-Path $projectRoot "contracts\phase1-auth-login-exchange-success-response.json"
$backendExchangeSuccess = Get-Content $backendExchangeSuccessPath -Raw | ConvertFrom-Json
Assert-JsonProperty -Object $backendExchangeSuccess -PropertyPath "data.accessToken" -Label "backend exchange success contract"
Assert-JsonProperty -Object $backendExchangeSuccess -PropertyPath "data.refreshToken" -Label "backend exchange success contract"
Assert-JsonProperty -Object $backendExchangeSuccess -PropertyPath "data.user.nickname" -Label "backend exchange success contract"

if ($failures.Count -gt 0) {
    Write-Host ""
    Write-Host "Preflight failed:" -ForegroundColor Red
    foreach ($failure in $failures) {
        Write-Host " - $failure" -ForegroundColor Red
    }
    exit 1
}

Write-Host ""
Write-Host "Preflight passed." -ForegroundColor Green
Write-Host "Checked files, asmdef references, UI binding markers, prototype data shape, and phase-1 field alignment markers."
