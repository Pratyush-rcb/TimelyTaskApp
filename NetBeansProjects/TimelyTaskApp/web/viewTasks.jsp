<%@ page session="true" %>
<%@ page import="java.util.*" %>

<%
    String user = (String) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<String[]> tasks = (List<String[]>) request.getAttribute("tasks");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Your Tasks</title>
    <style>
        body{
            font-family: 'Segoe UI';
            background: linear-gradient(120deg, #f6d365, #fda085);
            text-align:center;
        }
        table{
            margin:auto;
            margin-top:50px;
            border-collapse: collapse;
            width:80%;
            background:white;
            box-shadow:0 10px 25px rgba(0,0,0,0.2);
        }
        th, td{
            padding:12px;
            border:1px solid #ddd;
        }
        th{
            background:#66a6ff;
            color:white;
        }
    </style>
</head>
<body>

<h2> Your Tasks (Sorted by Deadline)</h2>

<table>
<tr>
    <th>Done</th>
    <th>Title</th>
    <th>Description</th>
    <th>Deadline</th>
    <th>Priority</th>
    <th>Status</th>
</tr>

<%
    for(String[] t : tasks){
%>
<tr>
    <td>
        <form action="completeTask" method="post">
            <input type="hidden" name="taskId" value="<%= t[5] %>">
            <input type="checkbox" onchange="this.form.submit()">
        </form>
    </td>
    <td><%= t[0] %></td>
    <td><%= t[1] %></td>
    <td><%= t[2] %></td>
    <td><%= t[3] %></td>
    <td><%= t[4] %></td>
</tr>
<%
    }
%>
</table>


<br>
<a href="dashboard.jsp"> Back to Dashboard</a>

</body>
</html>
