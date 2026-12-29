# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

Credentials such as the Jasypt master password and the AWS secret key are read through `${ENV_VAR}` placeholders (`JASYPT_ENCRYPTOR_PASSWORD`, `AWS_SECRET_KEY`) and documented in the README. Never commit a credential literal in a properties file; rotate any value that already reached git history.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-file-path-containment -->
### sec-file-path-containment — Contain user-supplied file names

Resolve user-supplied file names against a canonical base directory (`File.getCanonicalFile`) and reject any target that is not strictly inside it before any file I/O.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-java-deserialization -->
### sec-no-java-deserialization — No Java deserialization of request data

Cookies are a signed plain-data token (base64url role plus HMAC-SHA256) verified with `MessageDigest.isEqual`. Never call `ObjectInputStream.readObject` on request data, and use `MessageDigest.isEqual` for any secret or digest comparison.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-safe-response-output -->
### sec-safe-response-output — Encode reflected output and validate headers

Use `HtmlUtils.htmlEscape` for any value reflected into a response instead of a blacklist filter. Route request-derived response headers through `CustomerController.requireSafeHeaderValue`, and build `Location` headers with `buildCustomerLocation`, which emits only a same-origin relative path.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-read-only-context -->
### sec-spel-read-only-context — Evaluate user expressions in a read-only SpEL context

Evaluate user-supplied SpEL with `SimpleEvaluationContext.forReadOnlyDataBinding()`, never `StandardEvaluationContext`, which allows type references and constructors.
<!-- /harness-remediation -->
