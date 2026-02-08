package com.example.obssweektwo.PartThree.DependencyAppend;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/newlib")
public class TestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Ali","Veli"));
        people.add(new Person("Aliss","Veliaa"));
        people.add(new Person("Alidd","Veliff"));
        people.add(new Person("Alihh","Veligg"));
        req.setAttribute("people", people);
        req.getRequestDispatcher("/newlib.jsp").forward(req,resp);

    }
}
