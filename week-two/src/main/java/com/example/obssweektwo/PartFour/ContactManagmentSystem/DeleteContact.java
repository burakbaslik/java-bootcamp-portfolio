package com.example.obssweektwo.PartFour.ContactManagmentSystem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/deletecontact")
public class DeleteContact extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        int contactId = Integer.parseInt(req.getParameter("contact_id"));

        try (Connection conn = DBConnect.getConnection()) {
            String sql = "DELETE FROM contactlist WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1,contactId);
            stmt.executeUpdate();
        }catch (Exception e){
            e.printStackTrace();
        }

        resp.sendRedirect("/contactpage");
    }
}
