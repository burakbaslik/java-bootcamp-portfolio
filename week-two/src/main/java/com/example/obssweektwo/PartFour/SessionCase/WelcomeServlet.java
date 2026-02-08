package com.example.obssweektwo.PartFour.SessionCase;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/welcomecase")
public class WelcomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        Boolean loggedIn = (Boolean) (session != null ? session.getAttribute("loggedIn") : false);

        if (loggedIn != null && loggedIn) {
            PrintWriter out = resp.getWriter();
            resp.setContentType("text/html");
            out.println("<h1>Welcome, " + session.getAttribute("username") + "!</h1>");
            out.println("<form method='post' action='logoutcase'>");
            out.println("<input type='submit' value='Logout'>");
            out.println("</form>");
        } else {
            resp.sendRedirect("loginsession.html");
        }
    }
}
