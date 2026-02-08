package com.example.obssweektwo.PartTwo.InputServletCase;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/input")
public class InputServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //ServletContext reqYerineYazilacak = super.getServletContext(); //Bununla pp scope açabiliyoruz bunu yaptığımda her yerden erişebilirler
        int num = Integer.parseInt(req.getParameter("number"));
        num = num*10;
        req.setAttribute("calculatedResult", num);
        req.setAttribute("calculatedResult1", num*10);
        req.setAttribute("calculatedResult2", num*100);

        req.getRequestDispatcher("/result").forward(req,resp);

    }
}
