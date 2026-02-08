package com.example.obssweektwo.PartTwo.PhoneCase;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/*Telefon rehbesi yapalım. URL den parametre geçelim kullanıcı karşısında da telefon numarası, güncelleme için isim ve telefon numarası
güncellenebilecek, isim vermezsek herkesi yazsın yoksa key verilen yer yazsın. Loglama için Service methodu kullan*/
@WebServlet("/rehber")
public class PhoneNumberCase extends HttpServlet {
    PhoneNumService service = new PhoneNumService();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        service.service(req, resp);
    }

}
