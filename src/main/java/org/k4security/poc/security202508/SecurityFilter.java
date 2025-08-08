package org.k4security.poc.security202508;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class SecurityFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        var principal = req.getUserPrincipal();

        if (session == null) {
            if ((principal == null || principal.getName() == null || principal.getName().isBlank()) &&
                    !req.authenticate(resp)) {
                // resp.sendError(401);
                return;
            } else {
                principal = req.getUserPrincipal();
                session = req.getSession(true);
                session.setAttribute(Constants.SESSION_LOGIN_USER, principal.getName());
            }
        } else if (session.getAttribute(Constants.SESSION_LOGIN_USER) == null) {
            session.invalidate();
            resp.sendError(401);
            return;
        } else {
            Object u = session.getAttribute(Constants.SESSION_LOGIN_USER);
            if (u instanceof String) {
                if (principal != null && principal.getName() != null && !principal.getName().isBlank()) {
                    // verify consistency
                    if (!principal.getName().equals(u)) {
                        session.invalidate();
                        resp.sendError(401);
                        return;
                    }
                }
            } else {
                session.invalidate();
                resp.sendError(401);
                return;
            }

        }
        chain.doFilter(request, response);
    }

}
