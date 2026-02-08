package com.example.obssweektwo.PartThree.CookieLoginCase;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Map;

@WebServlet("/welcomecookie")
public class WelcomeCookieServlet extends HttpServlet {
        @Override
        protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
            String username = null;
            String token = null;

            for (Cookie cookie : req.getCookies()) {
                if (cookie.getName().equals("username")) {
                    username = cookie.getValue();
                } else if (cookie.getName().equals("sessionToken")) {
                    token = cookie.getValue();
                }
            }

            if (username != null && token != null) {
                Map<String, String> sessions = LoginCookieServlet.getSessions();
                if (token.equals(sessions.get(username))) {
                    resp.setContentType("text/html");
                    resp.getWriter().println("<h1>Welcome, " + username + "!</h1>");
                    return;
                }
            }

            resp.sendRedirect("logincookie.html");
        }


}
