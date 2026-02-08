package com.example.obssweektwo.PartTwo.PhoneCase;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class PhoneNumService extends HttpServlet {
    HashMap<String, String> hashmap = new HashMap<String, String>();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String key = req.getParameter("isim");
        resp.setContentType("text/plain;charset=UTF-8");
        String value = hashmap.get(key);
        resp.getWriter().println(key + " -> " + value);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, String[]> paramMap = req.getParameterMap();

        for (Map.Entry<String, String[]> entry : paramMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue()[0];
            hashmap.put(key, value);
        }

        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().println("Kayıtlar eklendi: " + paramMap.keySet());
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, String[]> paramMap = req.getParameterMap();

        for (Map.Entry<String, String[]> entry : paramMap.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue()[0];
            hashmap.put(key, value);
        }

        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().println("Kayıtlar güncellendi: " + paramMap.keySet());
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String key = req.getParameter("isim");

        String removed = hashmap.remove(key);

        resp.setContentType("text/plain;charset=UTF-8");
        if (removed != null) {
            resp.getWriter().println("Silindi: " + key);
        } else {
            resp.getWriter().println(key + " bulunamadı.");
        }
    }

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        String method = request.getMethod();

        if ("PUT".equalsIgnoreCase(method)) {
            doPut(request, response);
            return;
        } else if ("DELETE".equalsIgnoreCase(method)) {
            doDelete(request, response);
            return;
        }

        super.service(req, res);

    }
}
