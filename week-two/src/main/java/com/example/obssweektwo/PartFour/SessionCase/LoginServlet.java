package com.example.obssweektwo.PartFour.SessionCase;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/logincase")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");


        if ("admin".equals(username) && "1234".equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("loggedIn", true);
            session.setAttribute("username", username);
            resp.sendRedirect("welcomecase");
        } else {
            resp.getWriter().println("Invalid username or password. ");
            resp.getWriter().println("<a href='loginsession.html'>Try again</a>");
        }
    }
}
