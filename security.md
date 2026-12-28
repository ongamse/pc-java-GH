# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Keep credentials out of config

Jasypt master password and AWS keys are read from environment variables (JASYPT_ENCRYPTOR_PASSWORD, AWS_ACCESS_KEY, AWS_SECRET_KEY), never committed; values already in git history must be rotated.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-untrusted-input-sinks -->
### sec-untrusted-input-sinks — Constrain untrusted input before it reaches a sink

File paths from cookies are normalized and checked to stay under the static base directory; SpEL from requests is evaluated only in a restricted context; native deserialization of the auth cookie allowlists io.shiftleft.model.AuthToken.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-encode-and-validate-output -->
### sec-encode-and-validate-output — Encode output and validate headers

Request-derived text returned as HTML goes through HtmlUtils.htmlEscape. Header values pass requireSafeHeaderValue (no CR/LF or control characters), and Location headers are built from server config, not request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Use MessageDigest.isEqual for checksum, token and digest comparisons instead of String.equals.
<!-- /harness-remediation -->
