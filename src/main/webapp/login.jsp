<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Đăng nhập</title>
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
            width: 350px;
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
            background: #007bff;
            border: none;
            color: white;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
        }
        .btn:hover {
            background: #0069d9;
        }
        .error {
            color: red;
            text-align: center;
            margin-bottom: 10px;
        }
        .link {
            margin-top: 15px;
            text-align: center;
            font-size: 14px;
        }
        .link a {
            color: #007bff;
            text-decoration: none;
        }
        .link a:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>
<div class="card">
    <h2>Đăng nhập</h2>

    <% String err = (String)request.getAttribute("error");
       if(err != null){ %>
        <p class="error"><%= err %></p>
    <% } %>

    <form action="login" method="post">
        <div class="input-group">
            <label>Username</label>
            <input name="username" required/>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input name="password" type="password" required/>
        </div>

        <button class="btn" type="submit">Đăng nhập</button>
    </form>

    <div class="link">
        <a href="register.jsp">Chưa có tài khoản? Đăng ký</a>
    </div>
</div>
</body>
</html>
