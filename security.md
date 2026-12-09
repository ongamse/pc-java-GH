# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

Credentials (Jasypt master password, AWS keys) resolve from environment placeholders with no default so startup fails closed when unset. Never commit live secrets; rotate any value that was in git history.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Cookie checksums are compared with MessageDigest.isEqual on bytes instead of String.equals. Use constant-time comparison for any digest or token check.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-untrusted-cookie-decoding -->
### sec-untrusted-cookie-decoding — Bound and validate decoded cookies

Base64 cookies are length-limited and pattern-checked before decoding, decoded filenames are allowlisted, and the auth cookie is no longer Java-deserialized. Prefer signed tokens over serialized objects.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-encode-output -->
### sec-html-encode-output — Encode request-derived output

Controllers return request-derived strings through Spring HtmlUtils.htmlEscape. Encode by context rather than stripping tags.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-allowlist -->
### sec-spel-allowlist — Never evaluate user input as SpEL

The search parameter is gated by a strict literal-only allowlist before reaching the SpEL parser. Do not pass user input to expression evaluators.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-id-endpoint-authz -->
### sec-id-endpoint-authz — Authorize id-based lookups

Account and customer endpoints call a shared admin-session check before any repository access and fail closed with 403. New id-based endpoints should call the same check first.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-safe-location-headers -->
### sec-safe-location-headers — Validate response header values and redirect targets

Header values reject CR/LF and control characters via safeHeaderValue, and Location headers are built from allowlisted same-origin relative paths via customerLocation. Route new header or redirect values through these helpers.
<!-- /harness-remediation -->
