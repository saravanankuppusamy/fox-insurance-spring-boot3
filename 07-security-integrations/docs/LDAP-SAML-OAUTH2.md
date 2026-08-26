# External security integration notes
The runnable demo uses local JWT issuance so students need no external identity provider.

## LDAP
Use `spring-ldap-core` plus Spring Security LDAP support and configure directory URL, base DN, bind DN/password, and user/group search. Do not hard-code real credentials.

## SAML 2.0
Use `spring-security-saml2-service-provider`. A live SAML demo requires an Identity Provider and exchanged metadata/certificates.

## OAuth2 / OpenID Connect
See `application-oauth2-example.yml`. Replace placeholders with a training IdP. A real authorization-code flow requires client registration and redirect URI configuration.

## JWT demo
1. POST `/token?subject=alex&scope=policy.read`
2. Copy `access_token`.
3. GET `/api/policies` with `Authorization: Bearer <token>`.
4. Mint `scope=admin` and call `/api/admin/audit`.
