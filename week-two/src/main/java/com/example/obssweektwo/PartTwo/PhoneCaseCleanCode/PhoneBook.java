package com.example.obssweektwo.PartTwo.PhoneCaseCleanCode;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

public class PhoneBook extends HttpServlet {

    private final Map<String,String> phoneNumbers = new HashMap<>();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        PrintWriter out = resp.getWriter();
        String nameParam = req.getParameter("name");
        if(nameParam != null){
            out.printf("%s",phoneNumbers.getOrDefault(nameParam,"No record found"));
            return;
        }

        phoneNumbers.forEach((k,v)->{
            out.printf("%s %s", k,v);
        });
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nameParam = req.getParameter("name");
        String phoneParam = req.getParameter("phone");
        phoneNumbers.put(nameParam,phoneParam);
        resp.getWriter().printf("%s: %s",nameParam,phoneParam);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nameParam = req.getParameter("name");
        String phoneParam = req.getParameter("phone");
        if (!phoneNumbers.containsKey(nameParam)){
            resp.getWriter().println(nameParam+"not found in map please insert");
        }

        phoneNumbers.put(nameParam,phoneParam);
        resp.getWriter().println((nameParam)+": "+ phoneParam);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nameParam = req.getParameter("name");
        if (!phoneNumbers.containsKey(nameParam)){
            resp.getWriter().println(nameParam + " not found in map");
            return;
        }

        String value = phoneNumbers.remove(nameParam);

        resp.getWriter().println(nameParam + ": " + value);
    }

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        super.service(req, res);
    }
}
