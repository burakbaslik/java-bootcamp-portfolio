package com.example.obssweektwo.PartFour.ContactManagmentSystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/contactpage")
public class ContactListPage extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("loggedIn") == null) {
            resp.sendRedirect("/loginpage.html");
            return;
        }

        String username = (String) session.getAttribute("username");
        int userId = (int) session.getAttribute("userId");
        String search = req.getParameter("search");


        out.println("<h1>Welcome, " + username + "!</h1>");

        try(Connection conn = DBConnect.getConnection()){
            String sql;
            PreparedStatement stmt;
            if (search != null && !search.trim().isEmpty()) {
                sql = "SELECT id, name, phone FROM contactlist WHERE user_id = ? AND name LIKE ?";
                stmt = conn.prepareStatement(sql);
                stmt.setInt(1, userId);
                stmt.setString(2, "%" + search + "%");
            } else {
                sql = "SELECT id, name, phone FROM contactlist WHERE user_id = ?";
                stmt = conn.prepareStatement(sql);
                stmt.setInt(1, userId);
            }

            ResultSet rs = stmt.executeQuery();
            out.println("<form method='get' action='contactpage'>");
            out.println("<input type='text' name='search' placeholder='İsim ara'>");
            out.println("<input type='submit' value='Ara'>");
            out.println("</form><br>");
            out.println("<h2>Your Contact List:</h2>");
            out.println("<ul>");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String phone = rs.getString("phone");
                out.println("<li>" + name + " - " + phone + "</li>");
                out.println("<form method=\"post\" action=\"deletecontact\" style=\"display:inline;\">");
                out.println("<button type=\"submit\" name=\"contact_id\" value='" + id + "'>Sil</button>");
                out.println("</form>");
                out.print("<form method=\"get\" action=\"insertcontact\" style=\"display:inline;\">");
                out.print("<button type=\"submit\" name=\"contact_id\" value='" + id + "'>Edit</button>");
                out.print("</form>");
            }
            out.println("</ul>");
        } catch (SQLException e) {
            out.println("<p>Error retrieving contact list.</p>");
            e.printStackTrace(out);
        }

        out.println(" <a href=\"/insertcontact\"><p>Kullanıcı Ekle</p></a>");

        out.println("<form method='post' action='logoutcontact'>");
        out.println("<input type='submit' value='Çıkış yap'>");
        out.println("</form>");


    }
}
