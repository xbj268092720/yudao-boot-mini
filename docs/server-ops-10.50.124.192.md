# Server Ops: 10.50.124.192

## SSH Login

- Host: `10.50.124.192`
- User: `root`
- Password: `Cs2345@#$%.0116`

Command:

```bash
ssh root@10.50.124.192
```

## Docker Containers

List running containers:

```bash
docker ps --format "table {{.ID}}\t{{.Names}}\t{{.Image}}\t{{.Status}}"
```

Current key containers:

- MySQL: `yudao-mysql` (`mysql:8.0`)
- Redis: `yudao-redis` (`redis:7`)

## Enter MySQL (inside Docker)

Database connection (from host via docker exec):

```bash
docker exec -i yudao-mysql mysql -uroot -proot123
```

Directly select project DB:

```bash
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro
```

## Quick Health Checks

1) Check DB exists:

```bash
docker exec -i yudao-mysql mysql -uroot -proot123 -e "SHOW DATABASES;"
```

2) Check OAuth client for social app:

```bash
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro -e "SELECT id,client_id,status,scopes,authorized_grant_types,deleted,create_time FROM system_oauth2_client WHERE client_id='social-godot-app';"
```

3) Check social user profile table and recent data:

```bash
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro -e "SHOW CREATE TABLE social_user_profile\G"
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro -e "SELECT COUNT(*) AS total_profiles FROM social_user_profile;"
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro -e "SELECT id,tenant_id,user_id,device_id,nickname,deleted,create_time FROM social_user_profile ORDER BY id DESC LIMIT 10;"
```

4) Check token creation for mock-login:

```bash
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro -e "SELECT id,user_id,user_type,client_id,scopes,tenant_id,create_time,expires_time FROM system_oauth2_access_token WHERE client_id='social-godot-app' ORDER BY id DESC LIMIT 20;"
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro -e "SELECT id,user_id,user_type,client_id,scopes,tenant_id,create_time,expires_time FROM system_oauth2_refresh_token WHERE client_id='social-godot-app' ORDER BY id DESC LIMIT 20;"
```

5) Check API error logs for mock-login:

```bash
docker exec -i yudao-mysql mysql -uroot -proot123 ruoyi-vue-pro -e "SELECT id,request_url,request_params,user_id,user_type,application_name,exception_time,exception_name,exception_root_cause_message FROM infra_api_error_log WHERE request_url LIKE '%/app-api/social/auth/mock-login%' ORDER BY id DESC LIMIT 20;"
```

## Notes

- If commands return no rows for token tables and error logs, the request may not have reached token persistence stage; then check backend runtime logs first.
- MySQL CLI may show a warning for password on command line; this is expected in current ops mode.
