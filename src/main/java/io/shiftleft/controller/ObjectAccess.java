package io.shiftleft.controller;

import io.shiftleft.exception.ForbiddenException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Object-level authorization for record lookups by client-supplied id.
 * The only caller identity in this application is the HMAC-signed auth token
 * (stored in the server-side session after login, see AdminController), which
 * carries a role but no per-record owner, so record access is restricted to
 * authenticated administrators and fails closed for everybody else.
 */
final class ObjectAccess {

  private ObjectAccess() {
  }

  static void requireAdmin(HttpServletRequest request) {
    HttpSession session = request.getSession(false);
    Object auth = session == null ? null : session.getAttribute("auth");
    if (auth == null || !AdminController.isAdmin(auth.toString())) {
      throw new ForbiddenException();
    }
  }
}
