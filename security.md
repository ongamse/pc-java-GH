# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load credentials from the environment

Config such as application.properties and application-aws.properties reads the Jasypt password and AWS keys from environment placeholders (JASYPT_ENCRYPTOR_PASSWORD, AWS_ACCESS_KEY, AWS_SECRET_KEY). Never commit a credential; rotate any value that was already in git history.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-cookie-input -->
### sec-cookie-input — Treat cookie data as untrusted

Cookie values are length- and charset-checked before Base64 decoding, compared in constant time with MessageDigest.isEqual, deserialized only through a resolveClass allowlist (AuthToken), and canonicalized and confined to the base directory before any file access. Reuse these checks for any new cookie or request-derived input.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted -->
### sec-spel-restricted — Never evaluate user input with the default SpEL context

SearchController evaluates the request parameter in a restricted StandardEvaluationContext with no type locator, resolvers, accessors or bean resolver. Do not evaluate user-supplied expressions with the default context; prefer not evaluating them at all.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-response-encoding -->
### sec-response-encoding — Encode output and header values

Request-derived text returned as HTML goes through Spring HtmlUtils.htmlEscape. Header values go through sanitizeHeaderValue, and Location headers are built with customerLocation() so they stay same-origin relative paths.
<!-- /harness-remediation -->
