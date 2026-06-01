<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>
</head>

<body>

<h2>ĐĂNG NHẬP</h2>

<form method="post">

    Username:
    <input name="username">

    <br><br>

    Password:
    <input type="password"
           name="password">

    <br><br>

    <button>Login</button>

</form>

<p style="color:red">
    ${message}
</p>

</body>
</html>