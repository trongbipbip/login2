<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Đăng ký</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
            background: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .card {
            background: #fff;
            padding: 30px 35px;
            border-radius: 12px;
            box-shadow: 0 6px 18px rgba(0,0,0,0.12);
            width: 380px;
        }
        .card h2 {
            margin: 0 0 20px;
            text-align: center;
            font-size: 24px;
            color: #333;
        }
        .input-group {
            margin-bottom: 15px;
            display: flex;
            flex-direction: column;
        }
        .input-group label {
            font-size: 14px;
            margin-bottom: 6px;
            color: #444;
        }
        .input-group input {
            padding: 10px;
            border-radius: 6px;
            border: 1px solid #ccc;
            font-size: 15px;
        }
        .btn {
            width: 100%;
            padding: 12px;
            background: #28a745;
            border: none;
            color: white;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
        }
        .btn:hover {
            background: #218838;
        }
        .error {
            color: red;
            text-align: center;
            margin-bottom: 10px;
        }
        .back {
            margin-top: 15px;
            text-align: center;
            font-size: 14px;
        }
        .back a {
            color: #007bff;
            text-decoration: none;
        }
        .back a:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>
<div class="card">
    <h2>Đăng ký</h2>

    <% String err = (String)request.getAttribute("error");
       if(err != null){ %>
        <p class="error"><%= err %></p>
    <% } %>

    <form action="register" method="post">

        <div class="input-group">
            <label>Username</label>
            <input name="username" required/>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input name="password" type="password" required/>
        </div>

        <div class="input-group">
            <label>Họ tên</label>
            <input name="name"/>
        </div>

        <div class="input-group">
            <label>Ngày sinh</label>
            <input name="birth" type="date"/>
        </div>

        <div class="input-group">
            <label>Email</label>
            <input name="email" type="email"/>
        </div>

        <button class="btn" type="submit">Đăng ký</button>
    </form>

    <div class="back">
        <a href="login.jsp">← Quay lại đăng nhập</a>
    </div>
</div>
</body>
</html>
