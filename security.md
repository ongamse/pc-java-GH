# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-input-decode-validate -->
### sec-input-decode-validate — Validate untrusted encoded input before decoding

Cookie values are length-capped and checked against a strict Base64 alphabet before Base64.getDecoder().decode runs.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-deserialization-allowlist -->
### sec-deserialization-allowlist — Allowlist classes when deserializing

The auth cookie is read through an ObjectInputStream subclass whose resolveClass accepts only io.shiftleft.model.AuthToken. Any new class stored in the cookie must be added to that allowlist, or the cookie should move to a signed non-Java-serialization format.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-confinement -->
### sec-path-confinement — Confine user-supplied file names

Resolve user-supplied file names against the normalized absolute base directory and reject results that escape it, instead of concatenating onto a base path.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Never evaluate untrusted SpEL with the default context

Spring 4.3 has no SimpleEvaluationContext, so user expressions run in a StandardEvaluationContext with type locator, method, constructor, property and bean access disabled.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-encode-output -->
### sec-html-encode-output — Encode request data with HtmlUtils

Return request-derived values through Spring HtmlUtils.htmlEscape rather than stripping tags or keywords.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-values -->
### sec-header-values — Keep request data out of response headers

Build Location headers from constants and server-generated ids, and pass any other request-derived header value through headerSafe() to strip CR/LF.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare checksums in constant time

Use MessageDigest.isEqual for any checksum, MAC or token comparison instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

The Jasypt master password (JASYPT_ENCRYPTOR_PASSWORD) and the AWS keys (AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY) come from the environment. Never commit them; the previously committed values must be rotated.
<!-- /harness-remediation -->
