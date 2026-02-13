package com.timelytask.servlet;

import com.timelytask.db.DBConnection;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/completeTask")
public class CompleteTaskServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int taskId = Integer.parseInt(request.getParameter("taskId"));

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM tasks WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, taskId);
            ps.executeUpdate();

            response.sendRedirect("viewTasks");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
