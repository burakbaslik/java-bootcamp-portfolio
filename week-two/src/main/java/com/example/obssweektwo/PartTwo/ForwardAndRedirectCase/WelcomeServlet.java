package com.example.obssweektwo.PartTwo.ForwardAndRedirectCase;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nameParam = req.getParameter("username");
        String password = req.getParameter("password");
        resp.getWriter().println("Hello welcome " + nameParam + " - " + password);
        System.out.println("Hello welcome");
    }

}
