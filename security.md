# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Keep credentials out of committed config

Jasypt master password and AWS keys are read from JASYPT_ENCRYPTOR_PASSWORD, AWS_ACCESS_KEY_ID and AWS_SECRET_ACCESS_KEY through Spring placeholders. Never commit credential literals, and rotate any value that was already committed since it stays in git history.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-java-serialization-client-state -->
### sec-no-java-serialization-client-state — Do not deserialize client-held state

The admin auth cookie is now an HMAC-SHA256 signed role value (key from AUTH_COOKIE_SECRET) built by createAuthCookie in AdminController, replacing ObjectInputStream. Sign client-held state or keep it in a server-side session; never use Java serialization on request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-spel-on-request-data -->
### sec-no-spel-on-request-data — Never evaluate request data as an expression

SearchController treats the foo parameter as a literal string and no longer passes it to SpelExpressionParser. Use literal handling or allowlisted lookups for request-driven search.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-contain-user-paths -->
### sec-contain-user-paths — Containment-check user-supplied file paths

saveSettings resolves the cookie-supplied filename against a normalized base Path, rejects anything outside it, and re-checks the real parent path to block symlink escape. Apply the same resolve-then-startsWith check before any filesystem access driven by request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-encode-html-output -->
### sec-encode-html-output — HTML-encode request data on output

CustomerController.debug and SearchController.doGetSearch return HtmlUtils.htmlEscape output instead of keyword-stripped strings. Encode at the output sink rather than filtering input.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-safe-header-and-redirect -->
### sec-safe-header-and-redirect — Sanitize header values and redirect targets

Use sanitizeHeaderValue (strips CR/LF and control characters) for any request-derived header value, and buildCustomerLocation for Location headers so only a plain context path and the server-generated id are used.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare secrets and digests in constant time

Use MessageDigest.isEqual over bytes for any secret or digest comparison, as saveSettings now does, instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-bound-base64-input -->
### sec-bound-base64-input — Validate untrusted input before Base64 decoding

Cookie values are length-capped and checked against the strict Base64 alphabet before Base64.getDecoder().decode in CustomerController and AdminController.
<!-- /harness-remediation -->
