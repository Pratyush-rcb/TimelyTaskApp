<%@ page session="true" %>
<%
    String user = (String) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Add Task - TimelyTask</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(120deg, #84fab0, #8fd3f4);
            margin: 0;
            padding-top: 80px;
            text-align: center;
        }

        .box {
            background: white;
            width: 400px;
            margin: auto;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.2);
            animation: slideUp 0.8s ease;
        }

        h2 {
            margin-bottom: 20px;
        }

        input, textarea, select {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 6px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        button {
            background: #66a6ff;
            color: white;
            padding: 10px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
        }

        button:hover {
            background: #4d8df5;
        }

        @keyframes slideUp {
            from { transform: translateY(40px); opacity: 0; }
            to { transform: translateY(0); opacity: 1; }
        }

        .back {
            margin-top: 15px;
            display: inline-block;
            text-decoration: none;
            color: #333;
        }
    </style>
</head>
<body>

<div class="box">
    <h2> Add New Task</h2>

    <form action="addTask" method="post">
        <input type="text" name="title" placeholder="Task Title" required>

        <textarea name="description" placeholder="Task Description"></textarea>

        <input type="datetime-local" name="deadline" required>

        <select name="priority">
            <option value="High">High Priority</option>
            <option value="Medium" selected>Medium Priority</option>
            <option value="Low">Low Priority</option>
        </select>

        <button type="submit">Add Task</button>
    </form>

    <a class="back" href="dashboard.jsp"> Back to Dashboard</a>
</div>

</body>
</html>
