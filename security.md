# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-no-cookie-deserialization -->
### sec-no-cookie-deserialization — Sign cookie tokens, never natively deserialize them

The auth cookie is now '<role>.<base64url HMAC-SHA256>' verified with MessageDigest.isEqual; key comes from AUTH_TOKEN_SECRET. Never run ObjectInputStream on client-controlled data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Use MessageDigest.isEqual for any hash or signature comparison, as AdminController and CustomerController.saveSettings now do.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-containment -->
### sec-path-containment — Confine request-derived file paths

Canonicalize the target and require it to be strictly inside the canonical base directory before any file I/O, as saveSettings now does.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Never evaluate user input with the default SpEL context

SearchController evaluates with a restricted StandardEvaluationContext that has no type locator or constructor, method, property and bean resolvers.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-escape-responses -->
### sec-html-escape-responses — Escape controller output

Strings returned from handlers that include request-derived data go through HtmlUtils.htmlEscape and are served as text/plain.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-response-header-values -->
### sec-response-header-values — Validate values placed in response headers

Use safeHeaderValue() (rejects CR/LF/control characters) and customerLocation() (same-host relative path) for Location and Cookie headers built from request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

Jasypt master password and AWS keys come from JASYPT_ENCRYPTOR_PASSWORD, AWS_ACCESS_KEY_ID and AWS_SECRET_ACCESS_KEY. Never commit them; rotate values left in git history.
<!-- /harness-remediation -->
