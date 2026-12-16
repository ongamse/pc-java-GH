# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Keep credentials out of committed config

The Jasypt master password and the AWS secret key are resolved from environment variables (JASYPT_ENCRYPTOR_PASSWORD, AWS_SECRET_KEY) through Spring placeholders. Do not commit credentials to properties or workflow files, and rotate any value that was committed, since it stays in git history.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-escape -->
### sec-html-escape — HTML-escape strings returned to the browser

Controllers return user and database-derived strings through Spring's HtmlUtils.htmlEscape instead of blacklist filters such as stripping the word script. Use the same encoder for any new response body that is rendered as HTML.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-containment -->
### sec-path-containment — Contain user-supplied file names to a base directory

Resolve file names against a canonical base directory and reject results that fall outside it before touching the filesystem. Apply this to any file path built from request or cookie data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-request-in-headers -->
### sec-no-request-in-headers — Keep request data out of response headers

Location and Cookie header values are built from configured prefixes and validated ids, with CR and LF removed through the stripCrLf helper. Never build redirect targets from request-derived values.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Do not evaluate request data as SpEL with the default context

The search parameter is evaluated in a restricted StandardEvaluationContext with no type locator, method or constructor resolvers, property accessors or bean resolver. After a Spring upgrade, prefer SimpleEvaluationContext.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-deserialize-allowlist -->
### sec-deserialize-allowlist — Allowlist classes when deserializing cookie data

The auth cookie is read through an ObjectInputStream subclass whose resolveClass accepts only AuthToken, because Java 1.8 has no ObjectInputFilter. Prefer a signed, non-Java-serialization token format for new code.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare hashes and secrets in constant time

Use MessageDigest.isEqual on the byte arrays when comparing checksums, tokens or hashes, not String.equals.
<!-- /harness-remediation -->
