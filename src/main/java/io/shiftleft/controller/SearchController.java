package io.shiftleft.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Collections;
import org.springframework.expression.ConstructorResolver;
import org.springframework.expression.EvaluationException;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.MethodResolver;
import org.springframework.expression.PropertyAccessor;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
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

  @RequestMapping(value = "/search/user", method = RequestMethod.GET)
  public String doGetSearch(@RequestParam String foo, HttpServletResponse response, HttpServletRequest request) {
    java.lang.Object message = new Object();
    try {
      ExpressionParser parser = new SpelExpressionParser();
      Expression exp = parser.parseExpression(foo);
      message = (Object) exp.getValue(restrictedContext());
    } catch (Exception ex) {
      System.out.println(ex.getMessage());
    }
    // HTML-encode the evaluated, attacker-influenced result before it is returned
    return HtmlUtils.htmlEscape(String.valueOf(message));
  }

  /**
   * Evaluation context with no type lookup, no method/constructor invocation and no
   * property access, so attacker-supplied expressions are limited to literals and
   * operators and cannot reach arbitrary classes or objects.
   */
  private static StandardEvaluationContext restrictedContext() {
    StandardEvaluationContext context = new StandardEvaluationContext();
    context.setTypeLocator(typeName -> {
      throw new EvaluationException("Type references are not permitted: " + typeName);
    });
    context.setMethodResolvers(Collections.<MethodResolver>emptyList());
    context.setConstructorResolvers(Collections.<ConstructorResolver>emptyList());
    context.setPropertyAccessors(Collections.<PropertyAccessor>emptyList());
    context.setBeanResolver(null);
    return context;
  }
}
