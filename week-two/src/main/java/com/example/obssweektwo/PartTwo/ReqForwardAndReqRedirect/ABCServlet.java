package com.example.obssweektwo.PartTwo.ReqForwardAndReqRedirect;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

//abc sayfasındakilerini http metodlarını defe yönlendiriyoruz
//Post için posta gönderiyor get için gete gönderiyor
@WebServlet("/abc")
public class ABCServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().println("Hello from abc");
        System.out.println("Hello abc");
        req.getRequestDispatcher("/def").forward(req,resp);
        //Direkt yönlendirmek için aşağıdakini kullanıyoruz
        //resp.sendRedirect("/def");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().println("Hello from post abc");
        System.out.println("Hello post abc");
        req.getRequestDispatcher("/def").forward(req,resp);
    }
}
