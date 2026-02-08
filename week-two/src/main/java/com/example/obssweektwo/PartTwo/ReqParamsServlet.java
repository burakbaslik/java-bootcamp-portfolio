package com.example.obssweektwo.PartTwo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;

@WebServlet("/params")
public class ReqParamsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        extracted(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        extracted(req, resp);
    }

    private static void extracted(HttpServletRequest req, HttpServletResponse resp) {
        req.getParameterMap().forEach((k, v)->{
            try {
                resp.getWriter().println(k+"<-->"+ String.join(",",v));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
