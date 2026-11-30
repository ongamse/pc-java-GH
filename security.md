# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-env-secrets -->
### sec-env-secrets — Load secrets from the environment

Jasypt and AWS secrets in this repo are Spring placeholders (`${JASYPT_ENCRYPTOR_PASSWORD}`, `${AWS_SECRET_KEY}`) with no committed default, and secret values are never logged. Add new secrets the same way and rotate any value that was ever committed.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-signed-cookies -->
### sec-signed-cookies — Sign client-held state instead of deserializing it

The admin auth cookie is an HMAC-SHA256 signed `<role>.<sig>` token (key from `AUTH_TOKEN_SECRET`) checked with `MessageDigest.isEqual`, and is never deserialized. Size-limit and validate any other cookie before decoding it, and use `MessageDigest.isEqual` for every secret or hash comparison.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-containment -->
### sec-path-containment — Verify file paths stay inside the base directory

A filename allowlist is not enough on its own. Resolve user-influenced names against the absolute base directory, normalize, and check containment before opening the file, as `saveSettings` now does.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-output-encoding -->
### sec-output-encoding — HTML-escape request data in responses

Controllers return request-derived strings through `HtmlUtils.htmlEscape`. Stripping the word `script` is not encoding.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-headers-redirects -->
### sec-headers-redirects — Keep request data out of headers and redirect targets

Run any request-derived header value through `sanitizeHeaderValue`, and build `Location` values with `customerLocation()`, which only accepts plain path segments and falls back to a fixed root-relative path.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-input -->
### sec-spel-input — Never evaluate user input as a full SpEL expression

`SearchController` evaluates input in a restricted `StandardEvaluationContext` with method, constructor, property and type access removed. Do the same, or treat the input as literal data, for any new expression evaluation.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-object-authorization -->
### sec-object-authorization — Authorize before looking up records by client id

Call `ObjectAccess.requireAdmin` before any `findOne`, `save` or delete by a client-supplied id. The data model has no per-record owner, so access fails closed to admins with a 403.
<!-- /harness-remediation -->
