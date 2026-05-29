$projectRoot = Split-Path -Parent $PSScriptRoot
$dashboardPath = Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Mock\dashboard.json"
$feedPath = Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Mock\feed.json"
$unityChainPath = Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Mock\login-chain.json"
$unityHomeShellPath = Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Mock\home-shell.json"
$bootstrapConfigPath = Join-Path $projectRoot "unity-client\Assets\RuntimeAssets\Config\app-bootstrap.json"
$backendPath = Join-Path $projectRoot "backend-integration\mock-payloads.json"
$unityRequestContractPath = Join-Path $projectRoot "contracts\phase1-auth-login-onekey-unity-request.json"
$androidCallbackContractPath = Join-Path $projectRoot "contracts\phase1-auth-login-onekey-android-callback.json"
$backendExchangeRequestContractPath = Join-Path $projectRoot "contracts\phase1-auth-login-exchange-request.json"
$backendExchangeSuccessContractPath = Join-Path $projectRoot "contracts\phase1-auth-login-exchange-success-response.json"
$outputDir = Join-Path $PSScriptRoot "data"
$outputPath = Join-Path $outputDir "home-shell.json"
$chainOutputPath = Join-Path $outputDir "login-chain.json"

$dashboard = Get-Content $dashboardPath -Raw | ConvertFrom-Json
$feed = Get-Content $feedPath -Raw | ConvertFrom-Json
$bootstrapConfig = Get-Content $bootstrapConfigPath -Raw | ConvertFrom-Json
$backend = Get-Content $backendPath -Raw | ConvertFrom-Json
$unityRequestContract = Get-Content $unityRequestContractPath -Raw | ConvertFrom-Json
$androidCallbackContract = Get-Content $androidCallbackContractPath -Raw | ConvertFrom-Json
$backendExchangeRequestContract = Get-Content $backendExchangeRequestContractPath -Raw | ConvertFrom-Json
$backendExchangeSuccessContract = Get-Content $backendExchangeSuccessContractPath -Raw | ConvertFrom-Json

if (-not (Test-Path $outputDir)) {
    New-Item -ItemType Directory -Path $outputDir | Out-Null
}

$model = [ordered]@{
    loginExchange = $backend.loginExchange
    bootstrapPing = $backend.bootstrapPing
    dashboard = [ordered]@{
        onlineFriends = $dashboard.onlineFriends
        activeRooms = $dashboard.activeRooms
        unreadMessages = $dashboard.unreadMessages
        coins = $dashboard.coins
        bridgeStatus = $dashboard.bridgeStatus
    }
    bootstrapContext = [ordered]@{
        environmentName = $bootstrapConfig.environmentName
        apiBaseUrl = $bootstrapConfig.apiBaseUrl
        resourcePackageVersion = $bootstrapConfig.resourcePackageVersion
        hotUpdateMode = $bootstrapConfig.hotUpdateMode
        nativeBridgeMode = $bootstrapConfig.nativeBridgeMode
    }
    runtimePipeline = [ordered]@{
        entryPolicy = "boot-config -> bootstrap-ping -> login-shell"
        firstRemoteCall = "/client/bootstrap/ping"
        resourcePolicy = "check-bootstrap-then-enter-shell / $($bootstrapConfig.resourcePackageVersion)"
        networkTransport = "HTTP JSON"
        tokenPolicy = "guest-before-login"
    }
    requestBlueprints = @(
        [ordered]@{
            name = "Bootstrap Ping"
            method = "GET"
            path = "/client/bootstrap/ping"
            purpose = "load startup constraints and resource package version"
        }
        [ordered]@{
            name = "Login Exchange"
            method = "POST"
            path = "/client/auth/login/exchange"
            purpose = "exchange native or guest login result for backend session"
        }
    )
    diagnostics = [ordered]@{
        sessionState = "guest / Guest"
        bridgeMode = "$($bootstrapConfig.nativeBridgeMode) / frontend-form"
        resourceMode = "$($bootstrapConfig.hotUpdateMode) / $($bootstrapConfig.resourcePackageVersion)"
        networkHeaderPreview = "Authorization: none"
    }
    actionSummary = "Quick actions are ready for frontend-only interaction."
    feed = $feed.items
    messages = @(
        [ordered]@{
            title = "System Assistant"
            summary = "Bridge contract checklist is ready for the first Android callback test."
        }
        [ordered]@{
            title = "Room Owner"
            summary = "Tonight's featured room is prepared for a Unity 3D entrance card."
        }
        [ordered]@{
            title = "Operations"
            summary = "Push registration and upload ticket APIs still need real backend endpoints."
        }
    )
    rooms = @(
        [ordered]@{
            tag = "Featured"
            name = "Orbit Lounge"
            description = "Unity-first social room with 3D entrance, featured banner, and live-seat layout placeholder."
            meta = "128 seats | 37 online"
        }
        [ordered]@{
            tag = "Casual"
            name = "Tea Table"
            description = "Low-pressure chat room shell for quick matching and voice entrance demo."
            meta = "32 seats | 12 online"
        }
        [ordered]@{
            tag = "Event"
            name = "Weekend Stage"
            description = "Reserved for performance scene, RTC switch, and premium gifting integration."
            meta = "256 seats | 64 online"
        }
    )
    profile = [ordered]@{
        roomsJoined = 9
        friends = 18
        savedLooks = 3
    }
}

$model | ConvertTo-Json -Depth 10 | Set-Content -Path $outputPath -Encoding UTF8
$model | ConvertTo-Json -Depth 10 | Set-Content -Path $unityHomeShellPath -Encoding UTF8
$chainModel = [ordered]@{
    unityRequest = $unityRequestContract
    androidCallback = $androidCallbackContract
    backendExchangeRequest = $backendExchangeRequestContract
    backendExchangeSuccess = $backendExchangeSuccessContract
}
$chainModel | ConvertTo-Json -Depth 10 | Set-Content -Path $chainOutputPath -Encoding UTF8
$chainModel | ConvertTo-Json -Depth 10 | Set-Content -Path $unityChainPath -Encoding UTF8
Write-Host "Prototype mock data written to $outputPath"
Write-Host "Unity home shell data written to $unityHomeShellPath"
Write-Host "Prototype login chain data written to $chainOutputPath"
Write-Host "Unity login chain data written to $unityChainPath"
