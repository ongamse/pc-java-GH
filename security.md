# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-cookie-deserialize -->
### sec-cookie-deserialize — Constrain cookie-derived Base64 and deserialization

Cookie values are length- and alphabet-checked before Base64 decoding, and the admin cookie is deserialized only through an AuthToken-only resolveClass allowlist. Avoid deserializing cookie data, or sign it, in new code.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-canonical-path -->
### sec-canonical-path — Confine request-derived file paths

Request- or cookie-derived filenames are resolved against a canonical base directory and rejected unless the canonical target stays inside it. Reuse this check for any new file access.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted -->
### sec-spel-restricted — Never evaluate user input with a default SpEL context

The search endpoint evaluates user expressions with a context that has no type locator, constructor, method, property or bean resolvers. Prefer SimpleEvaluationContext after a Spring upgrade.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-encode -->
### sec-html-encode — Encode output written into HTML

Strings written into HTML responses go through HtmlUtils.htmlEscape rather than keyword stripping.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-values -->
### sec-header-values — Sanitize header values and redirect targets

Header values built from request data pass through sanitizeHeaderValue, and Location headers come from buildCustomerLocation, which emits only same-origin relative paths.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time -->
### sec-constant-time — Compare hashes in constant time

Use MessageDigest.isEqual for hash, MAC and token comparisons instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-config-secrets -->
### sec-config-secrets — Load credentials from the environment

The Jasypt master password is read from JASYPT_ENCRYPTOR_PASSWORD and startup fails if it is unset. Never commit it, and re-encrypt ENC() values under the new password.
<!-- /harness-remediation -->
