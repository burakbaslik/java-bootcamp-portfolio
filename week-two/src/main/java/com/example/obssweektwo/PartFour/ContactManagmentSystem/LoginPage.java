package com.example.obssweektwo.PartFour.ContactManagmentSystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/loginpageservlet")
public class LoginPage extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        try(Connection conn = DBConnect.getConnection()){
            String sql = "SELECT * FROM usertable WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("Giriş başarılı");
                int userId = rs.getInt("id");
                HttpSession session = req.getSession();
                session.setAttribute("loggedIn", true);
                session.setAttribute("username", username);
                session.setAttribute("userId",userId);
                resp.sendRedirect("/contactpage");
            } else {
                System.out.println("Giriş başarısız");
                resp.getWriter().println("Invalid username or password.");
            }
        } catch (Exception e){
            System.out.println("Giriş veritabanı başarısız");
            e.printStackTrace();
            resp.getWriter().println("Veritabanı hatası");
        }


    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().println("Login Page");
    }

}
