package com.example.obssweektwo.PartTwo.ForwardAndRedirectCase;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final Map<String,String> phoneNumbers = new HashMap<>();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nameParam = req.getParameter("username");
        String password = req.getParameter("password");
        if (nameParam != null && password != null) {
            String storedPassword = phoneNumbers.get(nameParam);
            if (storedPassword != null && storedPassword.equals(password)) {
                req.getRequestDispatcher("/welcome").forward(req,resp);
            } else {
                resp.sendRedirect("/error");
            }
        } else {
            resp.sendRedirect("/error");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nameParam = req.getParameter("username");
        String password = req.getParameter("password");
        phoneNumbers.put(nameParam,password);
        resp.getWriter().printf("%s: %s",nameParam,password);
    }



    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        super.service(req, res);
    }
}
