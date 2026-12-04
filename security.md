# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-deserialize-allowlist -->
### sec-deserialize-allowlist — Allowlist deserialized classes

Cookie data in this repo is never deserialized with a plain ObjectInputStream. AdminController uses a subclass whose resolveClass accepts only io.shiftleft.model.AuthToken, with size caps and a type check.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-request-eval -->
### sec-no-request-eval — Never evaluate request input

Request parameters are treated as data, not as expressions. SearchController no longer parses the foo parameter as SpEL; do not pass request values to expression parsers.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-containment -->
### sec-path-containment — Contain file paths to a base directory

Filenames from cookies or requests are resolved against a normalized absolute base Path and rejected unless the result stays inside it, as in CustomerController.saveSettings.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-response-encoding -->
### sec-response-encoding — Encode reflected output and build headers safely

Reflected values are HTML-escaped and served as text/plain with nosniff. Location headers are built with UriComponentsBuilder from a server-controlled base plus an encoded id, rejecting CR/LF.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Load master secrets from the environment

The Jasypt master password is read from JASYPT_ENCRYPTOR_PASSWORD and must never be committed. The previously committed value is in git history and has to be rotated, with ENC() values re-encrypted.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Digest and token comparisons use MessageDigest.isEqual instead of String.equals.
<!-- /harness-remediation -->
