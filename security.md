# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-deserialize-allowlist -->
### sec-deserialize-allowlist — Allowlist classes when deserializing

Never pass cookie or session data to ObjectInputStream without a resolveClass allowlist (AdminController restricts to io.shiftleft.model.AuthToken); prefer signed non-serialized tokens.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-normalize -->
### sec-path-normalize — Normalize user-derived file paths

Resolve user-derived filenames with toAbsolutePath().normalize() and reject anything that does not stay under the intended base directory.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Restrict SpEL evaluation

Evaluate user-supplied expressions only in a restricted evaluation context with no type locator, constructor, method or property resolvers.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

Keep encryptor passwords and cloud keys out of properties files; use env placeholders such as ${JASYPT_ENCRYPTOR_PASSWORD}, and rotate any value that was committed.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-escape-output -->
### sec-html-escape-output — Escape request-derived output

Return request-derived strings through HtmlUtils.htmlEscape; stripping or lowercasing keywords is not an encoder.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare checksums in constant time

Use MessageDigest.isEqual on bytes for checksum or secret comparisons instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-sanitize -->
### sec-header-sanitize — Sanitize header values and redirect targets

Route request-derived header or cookie values through sanitizeHeaderValue, and build Location headers with customerLocation so they stay same-origin.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-require-admin-session -->
### sec-require-admin-session — Authorize id-based lookups

Call AdminController.requireAdminSession before any lookup by client-supplied id; it fails closed with a 403.
<!-- /harness-remediation -->
