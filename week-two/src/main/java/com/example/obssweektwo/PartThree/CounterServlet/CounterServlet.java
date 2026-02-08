package com.example.obssweektwo.PartThree.CounterServlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/counter")
public class CounterServlet extends HttpServlet {
    private int count = 0;

    protected synchronized void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        count++;
        response.setContentType("text/plain");
        response.getWriter().println("Count: " + count);
    }
}

