# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-path-traversal -->
### sec-path-traversal — Confine user-supplied file names

Resolve user-supplied file names against an absolute base directory, normalize, and reject any result that does not start with the base (see CustomerController.saveSettings).
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Restrict SpEL evaluation

Evaluate untrusted expressions only with SimpleEvaluationContext.forReadOnlyDataBinding(); never use the default StandardEvaluationContext on request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-deserialization-allowlist -->
### sec-deserialization-allowlist — Allowlist deserialized classes

Deserialize request data only through an ObjectInputStream that allowlists the expected class in resolveClass (AdminController does this for AuthToken). The auth cookie is still unsigned, so move to a signed token or server-side session.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-encode-output -->
### sec-html-encode-output — HTML-encode reflected values

Encode request-derived strings with Spring HtmlUtils.htmlEscape before returning them as HTML instead of stripping tags.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-sanitize -->
### sec-header-sanitize — Sanitize response header values

Pass any request-derived value written to a response header through CustomerController.sanitizeHeaderValue to strip CR/LF and control characters.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Use MessageDigest.isEqual when comparing attacker-supplied digests or tokens with computed values.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load secrets from the environment

Keep credentials out of committed config: use Spring placeholders such as ${JASYPT_ENCRYPTOR_PASSWORD} and ${AWS_SECRET_KEY:}, or GitHub secrets. Values already committed remain in history and must be rotated.
<!-- /harness-remediation -->
