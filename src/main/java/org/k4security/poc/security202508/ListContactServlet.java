package org.k4security.poc.security202508;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

public class ListContactServlet extends HttpServlet {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private ContactService service = ContactService.getInstance();
    private final Gson gson = new Gson();
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uid = (String) req.getSession().getAttribute(Constants.SESSION_LOGIN_USER);
        ContactR[] rows = service.listContact(uid);
        resp.getWriter().write(gson.toJson(rows));
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uid = (String) req.getSession().getAttribute(Constants.SESSION_LOGIN_USER);
        ContactR[] rows = service.listContact(uid);
        resp.getWriter().write(gson.toJson(rows));
    }
}
