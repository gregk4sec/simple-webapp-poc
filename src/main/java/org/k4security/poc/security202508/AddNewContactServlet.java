package org.k4security.poc.security202508;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AddNewContactServlet extends HttpServlet {
    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private ContactService service = ContactService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        StringBuffer buf = new StringBuffer();
        buf.append("<html><head>Add new contact</head>");
        buf.append("<body><br><br><form action=\"./SubmitNewContact\" target=\"_self\" method=\"POST\">\r\n" +
                "  <label for=\"name\">Contact name:</label><br>\r\n" +
                "  <input type=\"text\" name=\"name\" value=\"\"><br><br>\r\n" +
                "  <label for=\"email\">Email:</label><br>\r\n" +
                "  <input type=\"text\" name=\"email\" value=\"\"><br><br>\r\n" +
                "  <label for=\"email\">Phone:</label><br>\r\n" +
                "  <input type=\"text\" name=\"phone\" value=\"\"><br><br>\r\n" +
                "  <label for=\"email\">verify_email:</label><br>\r\n" +
                "  <input type=\"text\" name=\"verify_email\" value=\"\"><br><br>\r\n" +
                "  <input type=\"submit\" value=\"Submit\">\r\n" + "</form></body>");
        buf.append("</html>");
        resp.getWriter().write(buf.toString());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String creatorEmail = req.getParameter("verify_email");
        String uid = (String) req.getSession().getAttribute(Constants.SESSION_LOGIN_USER);
        if (name == null || name.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parameter `name` is required!");
            return;
        }
        if (email == null || email.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parameter `email` is required!");
            return;
        }
        if (phone == null || phone.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parameter `phone` is required!");
            return;
        }
        if (creatorEmail == null || creatorEmail.isBlank()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parameter `verify_email` is required!");
            return;
        }
        ContactR entry = new ContactR(name, email, phone, creatorEmail, uid);
        service.addContact(entry);
        resp.getWriter().write("success");
    }
}
