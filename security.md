# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

Jasypt master password and AWS keys are read from env placeholders (JASYPT_ENCRYPTOR_PASSWORD, AWS_ACCESS_KEY, AWS_SECRET_KEY), never committed. Rotate any value that was ever in git history and re-encrypt ENC() values.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Use MessageDigest.isEqual for any secret or digest comparison, as in CustomerController.saveSettings, instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-validate-base64 -->
### sec-validate-base64 — Validate untrusted Base64 before decoding

Cookie-derived Base64 is checked for maximum length, length multiple of 4 and a strict charset before Base64.getDecoder().decode in CustomerController and AdminController.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-deserialization-allowlist -->
### sec-deserialization-allowlist — Allowlist classes when deserializing

AdminController.isAdmin deserializes the auth cookie through an ObjectInputStream subclass whose resolveClass accepts only io.shiftleft.model.AuthToken. Any new Java deserialization of cookie or session data must use that allowlist or a non-serialization format.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-escape-responses -->
### sec-html-escape-responses — HTML-escape data written to responses

Use HtmlUtils.htmlEscape for request-derived data returned in a response body (CustomerController.debug, SearchController.doGetSearch) rather than string-strip filters.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-and-redirect-safety -->
### sec-header-and-redirect-safety — Keep request data out of headers and redirects

Header values go through sanitizeHeaderValue to strip CR/LF and control characters, and Location headers are built by customerLocation, which accepts only a plain /segment context path. Use both for any new header or redirect.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-confinement -->
### sec-path-confinement — Confine file paths to a base directory

Untrusted filenames are resolved against the normalized static base directory with java.nio Path and rejected if they escape it, as in CustomerController.saveSettings.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Never evaluate user input with a default SpEL context

SearchController evaluates expressions in a restricted StandardEvaluationContext with no type locator, constructor, method or property resolvers and no bean resolver, because SimpleEvaluationContext is unavailable in Spring 4.3.
<!-- /harness-remediation -->
