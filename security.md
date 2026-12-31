# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-signed-auth-cookie -->
### sec-signed-auth-cookie — Sign auth cookies instead of serializing objects

Auth cookies are a signed plain-text payload (HMAC-SHA256, key from AUTH_TOKEN_SECRET) verified with a constant-time compare. Never use Java serialization for cookies or tokens.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load credentials from the environment

Credentials such as AWS keys and the Jasypt password are resolved from environment variables via placeholders and never committed. Rotate any value that was previously committed, and do not log secrets.
<!-- /harness-remediation -->
