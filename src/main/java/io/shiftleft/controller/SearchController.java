package io.shiftleft.controller;

import java.util.regex.Pattern;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.HtmlUtils;


/**
 * Search login
 */
@Controller
public class SearchController {

  private static final Pattern SAFE_LITERAL =
      Pattern.compile("^(?:'[A-Za-z0-9 _.,:@-]{0,100}'|[0-9]{1,18}(?:\\.[0-9]{1,18})?|true|false)$");

  @RequestMapping(value = "/search/user", method = RequestMethod.GET)
  public String doGetSearch(@RequestParam String foo, HttpServletResponse response, HttpServletRequest request) {
    java.lang.Object message = new Object();
    try {
      // Only plain literals (quoted string without quote chars, number, boolean) are evaluated.
      // Anything else (method calls, type refs, constructors, property chains) is rejected
      // so attacker-controlled input can never reach the SpEL evaluator as code.
      if (!SAFE_LITERAL.matcher(foo).matches()) {
        throw new IllegalArgumentException("Unsupported search expression");
      }
      ExpressionParser parser = new SpelExpressionParser();
      Expression exp = parser.parseExpression(foo);
      message = (Object) exp.getValue();
    } catch (Exception ex) {
      System.out.println(ex.getMessage());
    }
    // contextual HTML encoding of the value derived from the request parameter
    return HtmlUtils.htmlEscape(String.valueOf(message));
  }
}
