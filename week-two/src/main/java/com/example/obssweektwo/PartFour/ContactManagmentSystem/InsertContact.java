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

@WebServlet("/insertcontact")
public class InsertContact extends HttpServlet {

    private void showForm(HttpServletRequest req, HttpServletResponse resp, String id, String name, String phone, String errorMsg)
            throws IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        boolean isEdit = id != null && !id.isEmpty();

        out.println("<h2>" + (isEdit ? "Edit Contact" : "Add New Contact") + "</h2>");

        if (errorMsg != null) {
            out.println("<p style='color:red;'>" + errorMsg + "</p>");
        }

        out.println("<form method=\"post\" action=\"insertcontact\">");
        if (isEdit) {
            out.println("<input type='hidden' name='contact_id' value='" + id + "'>");
        }
        out.println("Name: <input type='text' name='name' value='" + (name != null ? name : "") + "'><br>");
        out.println("Phone: <input type='text' name='phone' value='" + (phone != null ? phone : "") + "'><br>");
        out.println("<input type='submit' value='" + (isEdit ? "Update" : "Add") + "'>");
        out.println("</form>");
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("contact_id");
        String name = null;
        String phone = null;

        if (id != null && !id.isEmpty()) {
            try (Connection conn = DBConnect.getConnection()) {
                String sql = "SELECT name, phone FROM contactlist WHERE id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, Integer.parseInt(id));
                var rs = stmt.executeQuery();

                if (rs.next()) {
                    name = rs.getString("name");
                    phone = rs.getString("phone");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        String errorMsg = (String) req.getAttribute("error");
        showForm(req, resp, id, name, phone, errorMsg);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        String id = req.getParameter("contact_id");
        String name = req.getParameter("name");
        String phone = req.getParameter("phone");

        if (name == null || name.trim().isEmpty() || phone == null || phone.trim().isEmpty()) {
            showForm(req, resp, id, name, phone, "İsim ve telefon boş bırakılamaz.");
            return;
        }

        try(Connection conn = DBConnect.getConnection()){
            if (id != null && !id.isEmpty()) {
                String sql = "UPDATE contactlist SET name = ?, phone = ? WHERE id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, name);
                stmt.setString(2, phone);
                stmt.setInt(3, Integer.parseInt(id));
                stmt.executeUpdate();
            } else {
                int userId = (int) session.getAttribute("userId");
                String sql = "INSERT INTO contactlist (user_id, name, phone) VALUES (?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, userId);
                stmt.setString(2, name);
                stmt.setString(3, phone);
                stmt.executeUpdate();
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        resp.sendRedirect("/contactpage");

    }
}
