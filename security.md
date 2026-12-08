# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-base64-untrusted -->
### sec-base64-untrusted — Validate untrusted Base64 before decoding

Cookie values are decoded through SafeBase64.decode, which enforces a length cap and the standard Base64 alphabet. Route any untrusted Base64 through it.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-java-deserialization -->
### sec-no-java-deserialization — No native deserialization of request data

The auth cookie is an HMAC-SHA256 signed role value (AuthCookie), never an ObjectInputStream payload. Set AUTH_COOKIE_SECRET in deployment and compare signatures with MessageDigest.isEqual.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare checksums in constant time

Checksum and MAC comparisons use MessageDigest.isEqual instead of String.equals to avoid timing side channels.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-confinement -->
### sec-path-confinement — Confine request-derived file paths

Resolve the name against the absolute normalized base directory and reject any target outside it before creating directories or files.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-expression-eval -->
### sec-no-expression-eval — Never evaluate request data as expressions

Request parameters are treated as literal data and never passed to SpEL or other expression or script engines. If expressions are needed, use SimpleEvaluationContext with an allowlist.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-output-encoding -->
### sec-output-encoding — Encode request-derived output

Request-derived strings written to HTML responses go through HtmlUtils.htmlEscape at the return site.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-and-redirect -->
### sec-header-and-redirect — Build headers and redirects from safe values

Header values go through sanitizeHeaderValue to drop CR/LF and control characters. Redirect Location targets come from fixed server-side paths (customerLocation), never raw request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-id-authorization -->
### sec-id-authorization — Authorize id-based lookups

Endpoints that load entities by client-supplied id call AuthCookie.requireAdminSession first, which returns 403 unless the signed admin session is present.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

Jasypt and AWS credentials resolve from JASYPT_ENCRYPTOR_PASSWORD, AWS_ACCESS_KEY_ID and AWS_SECRET_ACCESS_KEY. Rotate the old values, which remain in git history.
<!-- /harness-remediation -->
