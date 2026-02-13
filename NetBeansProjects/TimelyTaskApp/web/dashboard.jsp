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
    <title>TimelyTask Dashboard</title>
    <style>
        body {
            margin: 0;
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(120deg, #89f7fe, #66a6ff);
            height: 100vh;
            overflow: hidden;
        }

        .navbar {
            background: rgba(255,255,255,0.2);
            backdrop-filter: blur(10px);
            padding: 15px 40px;
            color: white;
            font-size: 22px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .container {
            text-align: center;
            margin-top: 100px;
            animation: fadeIn 1.5s ease-in-out;
        }

        h1 {
            color: white;
            font-size: 42px;
            margin-bottom: 40px;
        }

        .card {
            display: inline-block;
            background: white;
            padding: 30px 50px;
            margin: 20px;
            border-radius: 15px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
            transition: transform 0.3s, box-shadow 0.3s;
            cursor: pointer;
            text-decoration: none;
            color: #333;
            font-size: 20px;
            font-weight: bold;
        }

        .card:hover {
            transform: translateY(-10px);
            box-shadow: 0 15px 35px rgba(0,0,0,0.3);
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(40px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .logout {
            color: white;
            text-decoration: none;
            font-size: 16px;
            border: 1px solid white;
            padding: 6px 12px;
            border-radius: 6px;
        }

        .logout:hover {
            background: white;
            color: #66a6ff;
        }
    </style>
</head>

<body>

<div class="navbar">
    <div> TimelyTask</div>
    <div>
        Welcome, <b><%= user %></b> |
        <a class="logout" href="logout">Logout</a>
    </div>
</div>

<div class="container">
    <h1>Your Productivity Hub </h1>

    <a href="addTask.jsp" class="card"> Add New Task</a>
    <a href="viewTasks" class="card"> View All Tasks</a>
</div>

</body>
</html>
