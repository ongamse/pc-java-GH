# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secret-env -->
### sec-secret-env — Load master secrets from the environment

The Jasypt master password is read from JASYPT_ENCRYPTOR_PASSWORD and never committed. Rotate any value that was in history and re-encrypt ENC(...) properties with the new password.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare hashes in constant time

Compare client-supplied hashes or signatures with MessageDigest.isEqual, not String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-bounded-base64 -->
### sec-bounded-base64 — Bound untrusted Base64 before decoding

Check a maximum length and a strict Base64 charset before Base64.getDecoder().decode on cookie or header data (see AdminController.decodeBase64Bounded).
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-native-deserialization -->
### sec-no-native-deserialization — Never deserialize cookies with Java serialization

Auth cookie data is a plain role=<int> value validated by a strict regex, not ObjectInputStream. The cookie is still unsigned, so sign it with an HMAC in a follow-up.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-escape -->
### sec-html-escape — Escape request data written into responses

Use HtmlUtils.htmlEscape for request-derived output instead of keyword stripping.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-sanitize -->
### sec-header-sanitize — Sanitize response header values

Route request-derived header values through CustomerController.sanitizeHeaderValue, which strips CR, LF and control characters.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-confine -->
### sec-path-confine — Confine request-derived file paths

Resolve the path against the normalized absolute base directory and reject any target not strictly inside it.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-safe-redirect -->
### sec-safe-redirect — Build redirects server-side

Build Location headers with CustomerController.buildCustomerLocation, which accepts only a strict relative context path plus a numeric id.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted -->
### sec-spel-restricted — Never evaluate request data with a default SpEL context

Evaluate user expressions only in a restricted context with no type, method, constructor, property or bean access.
<!-- /harness-remediation -->
