# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-cookie-deserialization -->
### sec-cookie-deserialization — Allowlist classes when deserializing cookies

Cookie data is attacker-controlled, so it is read through a look-ahead ObjectInputStream that only resolves AuthToken, with a size cap, instead of a plain ObjectInputStream.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-settings-path -->
### sec-settings-path — Confine request-derived file names

Names taken from cookies are checked against a strict filename pattern, then resolved with getCanonicalFile and rejected unless the parent equals the canonical base directory.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Evaluate SpEL only in a restricted context

Request expressions are evaluated in a restricted context with no type lookup and no method, constructor or property resolvers, never in the default StandardEvaluationContext.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-escape-output -->
### sec-html-escape-output — HTML-escape request data in responses

Values that reach HTML responses, such as phoneNumber and SpEL results, go through Spring HtmlUtils.htmlEscape; stripping words like script is not a control.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-response-headers -->
### sec-response-headers — Keep request data out of response headers

Location headers are built as a relative reference from the saved entity's numeric id only, and any other request-derived header value is rejected if it holds CR, LF or control characters.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare hashes in constant time

Use MessageDigest.isEqual on bytes for any checksum, MAC or token comparison instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load master passwords from the environment

The Jasypt master password is read from JASYPT_ENCRYPTOR_PASSWORD, never committed. Rotate any value that was in history and re-encrypt ENC() values made with it.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-id-validation -->
### sec-id-validation — Validate ids before lookups

Reject non-positive ids and return 404 for missing rows instead of dereferencing null. The app has no auth context, so per-user ownership checks still need Spring Security.
<!-- /harness-remediation -->
