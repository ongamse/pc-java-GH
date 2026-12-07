# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-no-java-serialization-tokens -->
### sec-no-java-serialization-tokens — Do not deserialize cookie or session data

AdminController now uses an HMAC-SHA256 signed role token (key from AUTH_TOKEN_SIGNING_KEY) verified with MessageDigest.isEqual before parsing. Never use ObjectInputStream on request data, and set the signing key in every instance of a multi-instance deployment.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-validate-untrusted-input -->
### sec-validate-untrusted-input — Validate and confine untrusted cookie values

In CustomerController.saveSettings, validate the length and alphabet of Base64 cookie data before decoding, and resolve decoded file names against the normalized static/ base directory, rejecting any path that escapes it.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-never-eval-request-data -->
### sec-never-eval-request-data — Never evaluate request data as an expression

SearchController only evaluates a parsed SpEL expression when it is a plain literal, because this Spring version has no SimpleEvaluationContext. Do not pass request parameters to an expression parser.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-encode-and-guard-responses -->
### sec-encode-and-guard-responses — Encode output and guard response headers

Use HtmlUtils.htmlEscape for any user-derived string returned from a controller. Route header values through requireSafeHeaderValue and redirect targets through requireSameAppRedirectPath so CR/LF and off-site destinations are rejected.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests and tokens in constant time

Use MessageDigest.isEqual for any hash, MAC or token comparison instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-environment -->
### sec-secrets-from-environment — Load credentials from the environment

The Jasypt master password (JASYPT_ENCRYPTOR_PASSWORD) and the AWS secret key (AWS_SECRET_KEY) are read from the environment. The old values remain in git history and must be rotated, and the ENC() values under config/ must be re-encrypted under any new Jasypt password.
<!-- /harness-remediation -->
