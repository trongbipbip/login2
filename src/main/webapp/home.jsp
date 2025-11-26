<%@ page contentType="text/html;charset=UTF-8" language="java" pageEncoding="UTF-8" %>
<%@ page import="model.Member" %>
<%
    Member m = (Member) session.getAttribute("member");
    if(m == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trang chủ</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        h1 {
            color: #333;
            text-align: center;
            margin-bottom: 30px;
        }
        .user-info {
            position: absolute;
            left: 20px;
            top: 20px;
            background: white;
            padding: 15px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .menu {
            margin-top: 100px;
            text-align: center;
        }
        .menu a {
            display: inline-block;
            margin: 0 15px;
            padding: 10px 20px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            transition: background-color 0.3s;
        }
        .menu a:hover {
            background-color: #0056b3;
        }
        .logout {
            position: absolute;
            right: 20px;
            top: 20px;
        }
        .logout a {
            padding: 8px 15px;
            background-color: #dc3545;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .logout a:hover {
            background-color: #c82333;
        }
    </style>
</head>
<body>

    <h1>HỆ THỐNG QUẢN LÝ NHÂN CÔNG</h1>

    <div class="user-info">
        <strong>Người dùng:</strong> <%= m.getName() != null ? m.getName() : m.getUsername() %>
    </div>

    <div class="logout">
        <a href="login.jsp">Đăng xuất</a>
    </div>

    <div class="menu">
        <a href="employee">Quản lý nhân công</a>
        <a href="#">Ký hợp đồng</a>
        <a href="#">Thanh toán lương</a>
    </div>

</body>
</html>
