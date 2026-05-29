# Phase-1 Yudao Template

## Purpose

Provide a practical template for landing the first phase APIs inside `yudao-boot-mini`.

This is not a strict package-path requirement.
It is the recommended starting shape so Unity, Android, and backend discussions stay aligned.

## Recommended module naming

Use one focused client-facing module boundary for the first phase:

- `client bootstrap`
- `client auth`

Do not spread the first two APIs across unrelated admin or member modules.

## Suggested backend layering

### Controller layer

Suggested names:

- `AppClientBootstrapController`
- `AppClientAuthController`

Suggested responsibilities:

- receive client request
- validate request DTO
- call application service
- return standardized `CommonResult`

### Service layer

Suggested names:

- `ClientBootstrapAppService`
- `ClientAuthAppService`

Suggested responsibilities:

- compose response DTOs for the Unity client
- coordinate domain services
- keep client-facing flow logic out of controllers

### Domain or support services

Suggested names:

- `ClientVersionPolicyService`
- `ClientTokenService`
- `ClientAuthChannelService`

Suggested responsibilities:

- version gate lookup
- token issue and refresh
- channel-based login verification

## Suggested DTO naming

### Bootstrap Ping

Request DTO:

- `AppClientBootstrapPingReqVO`

Response DTO:

- `AppClientBootstrapPingRespVO`
- `AppClientFeatureFlagsRespVO`

### Login Exchange

Request DTO:

- `AppClientAuthExchangeReqVO`
- `AppClientDeviceInfoReqVO`

Response DTO:

- `AppClientAuthExchangeRespVO`
- `AppClientProfileRespVO`

## Suggested endpoint mapping

### Bootstrap Ping

Controller method:

- `getBootstrapPing()`

Path:

- `GET /app-api/client/bootstrap/ping`

### Login Exchange

Controller method:

- `postAuthExchange()`

Path:

- `POST /app-api/client/auth/exchange`

## Suggested response mapping

### Bootstrap Ping response

```java
public class AppClientBootstrapPingRespVO {
    private String serverTime;
    private String clientMinimumVersion;
    private String resourcePackageVersion;
    private Boolean reviewMode;
    private AppClientFeatureFlagsRespVO featureFlags;
}
```

### Login Exchange response

```java
public class AppClientAuthExchangeRespVO {
    private String accessToken;
    private String refreshToken;
    private Long expiresTime;
    private Boolean isNewUser;
    private AppClientProfileRespVO user;
}
```

## Suggested service skeleton

```java
public interface ClientBootstrapAppService {

    AppClientBootstrapPingRespVO buildBootstrapPing(String clientVersion, String clientBuild);
}
```

```java
public interface ClientAuthAppService {

    AppClientAuthExchangeRespVO exchangeLogin(AppClientAuthExchangeReqVO reqVO);
}
```

## Suggested controller skeleton

```java
@Tag(name = "App Client Bootstrap")
@RestController
@RequestMapping("/app-api/client/bootstrap")
public class AppClientBootstrapController {

    @Resource
    private ClientBootstrapAppService clientBootstrapAppService;

    @GetMapping("/ping")
    public CommonResult<AppClientBootstrapPingRespVO> getBootstrapPing(
            @RequestHeader(value = "X-Client-Version", required = false) String clientVersion,
            @RequestHeader(value = "X-Client-Build", required = false) String clientBuild) {
        return CommonResult.success(clientBootstrapAppService.buildBootstrapPing(clientVersion, clientBuild));
    }
}
```

```java
@Tag(name = "App Client Auth")
@RestController
@RequestMapping("/app-api/client/auth")
public class AppClientAuthController {

    @Resource
    private ClientAuthAppService clientAuthAppService;

    @PostMapping("/exchange")
    public CommonResult<AppClientAuthExchangeRespVO> postAuthExchange(
            @Valid @RequestBody AppClientAuthExchangeReqVO reqVO) {
        return CommonResult.success(clientAuthAppService.exchangeLogin(reqVO));
    }
}
```

## Suggested implementation order

1. define `ReqVO` and `RespVO`
2. add controller methods with mock service return
3. let Unity replace `bootstrap ping` mock first
4. let Unity replace `login exchange` mock second
5. only after that connect real native SDK verification logic

## What to keep out of phase-1

- payment order creation implementation
- IM token persistence strategy
- RTC room lifecycle orchestration
- identity verification workflow branching
- push registration persistence

These can all wait until the bootstrap and login chain is stable.
