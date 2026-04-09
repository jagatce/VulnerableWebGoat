package org.owasp.webgoat.plugin;

import org.owasp.webgoat.assignments.Endpoint;
import org.owasp.webgoat.i18n.PluginMessages;
import org.owasp.webgoat.session.UserSessionData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Created by jason on 9/30/17.
 */

public class CSRFGetXhrFlag extends Endpoint {

    @Autowired
    UserSessionData userSessionData;
    @Autowired
    private PluginMessages pluginMessages;

    @RequestMapping(produces = {"application/json"}, method = RequestMethod.GET)
    @ResponseBody
    public Map<String, Object> invoke(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Map<String,Object> response = new HashMap<>();

        // Recommended: Use Spring Security's CSRF protection, which checks Origin header and CSRF token.
        // Example:
        // - Require and validate a CSRF token parameter/value in the request session.
        // - Validate both Origin and Referer headers against trusted origins/hosts.
        // See: https://docs.spring.io/spring-security/site/docs/current/reference/html5/#csrf

        // Example placeholder implementation
        String csrfTokenFromSession = (String) req.getSession().getAttribute("CSRF_TOKEN");
        String csrfTokenFromRequest = req.getParameter("csrfToken");
        if (csrfTokenFromSession != null && csrfTokenFromSession.equals(csrfTokenFromRequest)) {
            Random random = new Random();
            userSessionData.setValue("csrf-get-success", random.nextInt(65536));
            response.put("success",true);
            response.put("message",pluginMessages.getMessage("csrf-get-null-referer.success"));
            response.put("flag",userSessionData.getValue("csrf-get-success"));
        } else {
            response.put("success", false);
            response.put("message", "CSRF validation failed");
            response.put("flag", null);
        }

        return response;

    }

    @Override
    public String getPath() {
        return "/csrf/get-xhr-flag";
    }
}