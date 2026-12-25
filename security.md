# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-path-canonicalize -->
### sec-path-canonicalize — Canonicalize untrusted file names

Cookie- or request-derived file names are resolved against a fixed base directory with getCanonicalFile() and rejected unless the result stays under that base (see CustomerController.saveSettings). Do the same before any file I/O on untrusted names.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-spel-restricted-context -->
### sec-spel-restricted-context — Never evaluate user input in the default SpEL context

SearchController evaluates the user expression in a locked-down StandardEvaluationContext with no type locator, bean, method, constructor or property resolvers. This project is on Spring 4.3.6, which has no SimpleEvaluationContext, so keep that restricted context for any expression built from request data.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-no-java-deserialization -->
### sec-no-java-deserialization — Do not Java-deserialize cookies

The auth cookie is a signed base64url(role).HMAC-SHA256 token verified with MessageDigest.isEqual before it is parsed; never run ObjectInputStream on cookie or session data. The signing key comes from AUTH_TOKEN_SECRET, so set it in every deployment.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-secrets-from-env -->
### sec-secrets-from-env — Keep credentials out of committed config

The Jasypt master password and AWS keys are supplied at runtime (JASYPT_ENCRYPTOR_PASSWORD, AWS_ACCESS_KEY_ID, AWS_SECRET_ACCESS_KEY) and committed properties files carry no values or defaults. Values committed earlier remain in git history and must be rotated.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-html-escape-output -->
### sec-html-escape-output — HTML-escape reflected data

Strings that echo request data to the browser go through HtmlUtils.htmlEscape(...), the encoder CustomerController.debugEscaped already uses. Stripping a keyword such as script is not encoding.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-header-values -->
### sec-header-values — Validate request-derived header values

Use CustomerController.safeHeaderValue() for any response header built from request data; it rejects CR, LF and other control characters.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-redirect-target -->
### sec-redirect-target — Build redirect targets from fixed components

Location headers come from CustomerController.customerLocation(id), which combines the configured server.context-path with the numeric id instead of request.getContextPath(). Reuse it for new redirects so callers cannot choose the destination.
<!-- /harness-remediation -->

<!-- harness-remediation:sec-constant-time-compare -->
### sec-constant-time-compare — Compare digests and tokens in constant time

Checksums and tokens are compared with MessageDigest.isEqual on their bytes rather than String.equals. Apply this to any digest or token check in the controllers.
<!-- /harness-remediation -->
