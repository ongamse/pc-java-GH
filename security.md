# Security

Security rules for this repository. Marked blocks are maintained by Harness remediation. Text outside those blocks is left as written.


<!-- harness-remediation:sec-path-containment -->
### sec-path-containment — Contain file paths built from request data

Filenames taken from cookies or request parameters must be normalized to an absolute path and checked with Path.startsWith against the intended base directory before any file is opened or written; reject the request otherwise.
<!-- /harness-remediation -->
