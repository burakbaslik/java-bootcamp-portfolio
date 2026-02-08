package com.example.obssweektwo.PartTwo.PhoneCaseCleanCode;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/telefon")
public class PhoneCaseMain extends HttpServlet {
    PhoneBook service = new PhoneBook();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        service.service(req, resp);
    }
}
