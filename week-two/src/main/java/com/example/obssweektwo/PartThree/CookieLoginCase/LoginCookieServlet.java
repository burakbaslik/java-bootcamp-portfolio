package com.example.obssweektwo.PartThree.CookieLoginCase;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@WebServlet("/logincookie")
public class LoginCookieServlet extends HttpServlet {
    private static final Map<String, String> users = new HashMap<>();
    private static final Map<String, String> sessions = new HashMap<>();

    static {
        users.put("user1", "pass1");
        users.put("admin", "admin123");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (users.containsKey(username) && users.get(username).equals(password)) {
            String token = UUID.randomUUID().toString();
            sessions.put(username, token);

            Cookie cookie = new Cookie("sessionToken", token);
            cookie.setMaxAge(60 * 10); // 10 dakika
            resp.addCookie(cookie);

            Cookie userCookie = new Cookie("username", username);
            resp.addCookie(userCookie);

            resp.sendRedirect("welcomecookie");
        } else {
            resp.sendRedirect("logincookie.html?error=1");
        }
    }

    // Map'e erişim için getter
    public static Map<String, String> getSessions() {
        return sessions;
    }
}

