# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-untrusted-cookie-input -->
### sec-untrusted-cookie-input — Validate and sign cookie data before use

Cookie values are Base64-bounded (4096 chars, strict alphabet) before decoding, and the auth cookie is a Base64 '<role>:<HMAC-SHA256>' token checked with MessageDigest.isEqual instead of native Java deserialization. Set AUTH_TOKEN_SECRET in every deployment.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-containment -->
### sec-path-containment — Contain user-supplied file names

Resolve user-controlled file names with toAbsolutePath().normalize() and require the result to stay strictly under the intended base directory, failing closed otherwise.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-spel-on-input -->
### sec-no-spel-on-input — Never evaluate request input as SpEL with the default context

Spring 4.3 has no SimpleEvaluationContext, so request-derived expressions must use a StandardEvaluationContext stripped of type, method, constructor, property and bean resolvers.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-output-encoding -->
### sec-output-encoding — HTML-encode request-derived output

Return request-derived strings from controllers through Spring HtmlUtils.htmlEscape, the encoder already used in debugEscaped.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-response-headers -->
### sec-response-headers — Keep request data out of response headers

Reject CR/LF in any request-derived header value with requireNoCrLf before setHeader, and build Location targets from fixed relative paths rather than request.getContextPath().
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests and secrets in constant time

Use MessageDigest.isEqual on bytes for any digest, token or secret comparison instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load credentials from the environment

Properties files reference credentials through env placeholders such as ${JASYPT_ENCRYPTOR_PASSWORD} and ${AWS_SECRET_ACCESS_KEY:}; never commit the value. Previously committed values remain in git history and must be rotated.
<!-- /harness-remediation -->
