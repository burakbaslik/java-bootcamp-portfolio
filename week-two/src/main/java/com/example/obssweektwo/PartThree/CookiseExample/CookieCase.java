package com.example.obssweektwo.PartThree.CookiseExample;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.eclipse.tags.shaded.org.apache.bcel.generic.CPInstruction;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@WebServlet("/cookie")
public class CookieCase extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cookie c = new Cookie("test","test");
        c.setHttpOnly(true);
        c.setMaxAge((int)TimeUnit.HOURS.toSeconds(5));
        resp.addCookie(c); // HTTP ile 5 saatliğine cookie addledik
    }
}
