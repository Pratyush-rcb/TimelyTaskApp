package com.timelytask.servlet;

import com.timelytask.db.DBConnection;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/viewTasks")
public class ViewTasksServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        int userId = (int) session.getAttribute("userId");

        List<String[]> tasks = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM tasks WHERE user_id=? ORDER BY deadline ASC";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String[] task = new String[6];
                task[0] = rs.getString("title");
                task[1] = rs.getString("description");
                task[2] = rs.getString("deadline");
                task[3] = rs.getString("priority");
                task[4] = rs.getString("status");
                task[5] = rs.getString("id");

                tasks.add(task);
            }

            request.setAttribute("tasks", tasks);
            RequestDispatcher rd = request.getRequestDispatcher("viewTasks.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
