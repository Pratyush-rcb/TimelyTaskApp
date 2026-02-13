package com.timelytask.servlet;

import com.timelytask.db.DBConnection;
import com.timelytask.util.EmailUtil;

import java.io.IOException;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // ✅ Successful login
                HttpSession session = request.getSession(true);
                session.setAttribute("user", rs.getString("name"));   // for dashboard UI
                session.setAttribute("userId", rs.getInt("id"));      // for tasks table

                // ✅ Send reminders for tasks due soon
                checkReminders(rs.getInt("id"), email);

                // Redirect to dashboard
                response.sendRedirect("dashboard.jsp");

            } else {
                response.sendRedirect("login.jsp?error=1");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Method to send email reminders
    private void checkReminders(int userId, String email) {
        try {
            Connection con = DBConnection.getConnection();

            // Select tasks due in next 30 minutes and reminder not sent
            String query = "SELECT * FROM tasks WHERE user_id=? AND deadline <= NOW() + INTERVAL 30 MINUTE AND reminder_sent = FALSE";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String title = rs.getString("title");
                String deadline = rs.getString("deadline");

                // Send email using EmailUtil
                EmailUtil.sendEmail(
                       email,
    "Task Reminder - TimelyTask",
    title,
    deadline
                );

                // Mark as reminder sent
                PreparedStatement update = con.prepareStatement(
                        "UPDATE tasks SET reminder_sent = TRUE WHERE id=?"
                );
                update.setInt(1, rs.getInt("id"));
                update.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
