package com.example.obssweektwo.PartTwo.InputServletCase;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/result")
public class ResultServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int i1 = (int) req.getAttribute("calculatedResult");
        int i2 = (int) req.getAttribute("calculatedResult1");
        int i3 = (int) req.getAttribute("calculatedResult2");

        resp.getWriter().printf("Num:%d, Num1:%d, Num2:%d", i1,i2,i3);

    }
}
