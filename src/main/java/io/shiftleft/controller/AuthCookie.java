package io.shiftleft.controller;

import io.shiftleft.exception.ForbiddenRequestException;
import io.shiftleft.model.AuthToken;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Creates and verifies the "auth" cookie value. The value is a plain-text role
 * protected by an HMAC-SHA256 signature, so no Java native deserialization of
 * client supplied data is needed. The signing key is read from the
 * AUTH_COOKIE_SECRET environment variable; when it is not set a random
 * per-process key is used (cookies then become invalid after a restart).
 */
final class AuthCookie {

  // upper bound for the base64 auth cookie value (cookies are limited to a few KB)
  static final int MAX_ENCODED_LENGTH = 4096;

  private static final String HMAC_ALGORITHM = "HmacSHA256";
  private static final byte[] KEY = loadKey();

  private AuthCookie() {
  }

  private static byte[] loadKey() {
    String configured = System.getenv("AUTH_COOKIE_SECRET");
    if (configured != null && !configured.isEmpty()) {
      return configured.getBytes(StandardCharsets.UTF_8);
    }
    byte[] random = new byte[32];
    new SecureRandom().nextBytes(random);
    return random;
  }

  private static byte[] sign(String payload) {
    try {
      Mac mac = Mac.getInstance(HMAC_ALGORITHM);
      mac.init(new SecretKeySpec(KEY, HMAC_ALGORITHM));
      return mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
    } catch (NoSuchAlgorithmException | java.security.InvalidKeyException e) {
      throw new IllegalStateException("HMAC unavailable", e);
    }
  }

  private static String toHex(byte[] bytes) {
    StringBuilder sb = new StringBuilder(bytes.length * 2);
    for (byte b : bytes) {
      sb.append(String.format("%02x", b));
    }
    return sb.toString();
  }

  /**
   * Builds the signed, base64 encoded cookie value for the given token.
   */
  static String create(AuthToken token) {
    String payload = Integer.toString(token.getRole());
    String value = payload + ":" + toHex(sign(payload));
    return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
  }

  /**
   * Authorization guard for endpoints that load records by a client supplied id. The caller
   * must hold a session established by /admin/login whose auth value is a validly signed
   * admin cookie; otherwise a ForbiddenRequestException (HTTP 403) is thrown (fail closed).
   */
  static void requireAdminSession(HttpServletRequest request) {
    HttpSession session = request.getSession(false);
    Object auth = session == null ? null : session.getAttribute("auth");
    if (auth == null || !isAdmin(auth.toString())) {
      throw new ForbiddenRequestException();
    }
  }

  /**
   * Verifies the signature of a cookie value and returns whether it carries the admin role.
   * Any malformed or tampered value yields false.
   */
  static boolean isAdmin(String cookieValue) {
    try {
      String value = new String(SafeBase64.decode(cookieValue, MAX_ENCODED_LENGTH), StandardCharsets.UTF_8);
      String[] parts = value.split(":", -1);
      if (parts.length != 2) {
        return false;
      }
      String expected = toHex(sign(parts[0]));
      boolean validSignature = MessageDigest.isEqual(
          expected.getBytes(StandardCharsets.UTF_8), parts[1].getBytes(StandardCharsets.UTF_8));
      if (!validSignature) {
        return false;
      }
      return Integer.parseInt(parts[0]) == AuthToken.ADMIN;
    } catch (RuntimeException ex) {
      return false;
    }
  }
}
