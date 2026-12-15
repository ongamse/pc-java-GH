# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-cookie-deserialization -->
### sec-cookie-deserialization — Allowlist classes when deserializing cookies

Cookie data is decoded and deserialized in AdminController; use an ObjectInputStream subclass whose resolveClass only permits io.shiftleft.model.AuthToken, and canonicalize any file name taken from decoded cookie data before using it in a path.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-reflected-output-encoding -->
### sec-reflected-output-encoding — HTML-encode reflected values

Controllers that return request-derived strings must pass them through HtmlUtils.htmlEscape rather than stripping tags.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-http-header-values -->
### sec-http-header-values — Route request data in headers through the helpers

Build Location headers with CustomerController.customerLocation and pass any other request-derived header value through safeHeaderValue so CR/LF and off-origin targets are rejected.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-untrusted-input -->
### sec-spel-untrusted-input — Evaluate untrusted SpEL in a restricted context

Use SimpleEvaluationContext.forReadOnlyDataBinding() for any expression derived from a request, never the default StandardEvaluationContext.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Use MessageDigest.isEqual for digest and token comparisons instead of String.equals.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-jasypt-master-password -->
### sec-jasypt-master-password — Keep the Jasypt master password out of git

jasypt.encryptor.password resolves from JASYPT_ENCRYPTOR_PASSWORD at startup; supply it through the environment and never commit it.
<!-- /harness-remediation -->
