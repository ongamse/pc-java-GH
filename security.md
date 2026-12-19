# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-jasypt-password-env -->
### sec-jasypt-password-env — Keep the Jasypt master password out of git

The Jasypt master password is supplied at runtime through JASYPT_ENCRYPTOR_PASSWORD, never committed in application.properties. After it is rotated, re-encrypt the ENC(...) values in the config properties files.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests in constant time

Cookie checksums and other secret digests are compared with MessageDigest.isEqual on their bytes, not String.equals, which leaks timing.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-native-deserialization -->
### sec-no-native-deserialization — No Java deserialization of cookies

The auth cookie is a Base64 role:<int> token parsed with Integer.parseInt, so ObjectInputStream never sees request data. The token is still unsigned, so add an HMAC with a configured secret if real auth integrity is needed.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-encode-output -->
### sec-html-encode-output — Encode output at the sink

Request-derived values returned in a response body go through Spring HtmlUtils.htmlEscape at the point of return. Do not strip substrings such as 'script' instead.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-crlf -->
### sec-header-crlf — Strip CR/LF from header values

Request-derived values placed in response headers pass through CustomerController.stripHeaderControlChars, which removes CR, LF and other control characters. Use it for any new header built from request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-path-containment -->
### sec-path-containment — Contain user-named file paths

File names taken from requests are canonicalized and must resolve under the canonicalized base directory, otherwise the request is rejected. Apply the same check to any new user-named path.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-relative-redirects -->
### sec-relative-redirects — Emit only relative redirect targets

Location headers are built with CustomerController.buildCustomerLocation, which only produces a root-relative path (no //, backslash, scheme or host) and URL-encodes the id. Reuse it for any new redirect.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-spel-on-user-input -->
### sec-no-spel-on-user-input — Do not evaluate user input as SpEL

SearchController evaluates the request expression in a restricted context with no type lookup, method or constructor resolvers, or property accessors. Prefer SimpleEvaluationContext once Spring is upgraded past 4.3.15.
<!-- /harness-remediation -->
