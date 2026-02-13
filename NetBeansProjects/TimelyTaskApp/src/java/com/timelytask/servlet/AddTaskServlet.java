package com.timelytask.servlet;

import com.timelytask.db.DBConnection;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/addTask")
public class AddTaskServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    try {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String deadline = request.getParameter("deadline");
        String priority = request.getParameter("priority");

        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");

        Connection con = DBConnection.getConnection();

        String query = "INSERT INTO tasks(user_id, title, description, deadline, priority, status) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, userId);
        ps.setString(2, title);
        ps.setString(3, description);
        ps.setString(4, deadline);
        ps.setString(5, priority);
        ps.setString(6, "Pending");

        ps.executeUpdate();

        // ✅ go back to dashboard
        response.sendRedirect("dashboard.jsp");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}