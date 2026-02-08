package com.example.obssweektwo.PartThree.TimeServletCase;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.time.LocalTime;

@WebServlet("/time")
public class TimeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)

    throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        LocalTime time = LocalTime.now();
        out.println("<p>Current time: <strong>" + time.withSecond(0).withNano(0) + "</strong></p>");
    }
}

