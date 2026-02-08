package com.example.obssweektwo.PartTwo.RequestServletExercise;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


@WebServlet("/origin")
public class OriginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ServletContext context = super.getServletContext();
        int num = Integer.parseInt(req.getParameter("number"));
        num = num*10;
        context.setAttribute("calculatedResult", num);
        context.setAttribute("calculatedResult1", num*10);
        context.setAttribute("calculatedResult2", num*100);

        resp.sendRedirect("/target");
    }


}
