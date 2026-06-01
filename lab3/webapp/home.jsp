<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>

<body>

<h1>TRANG CHỦ</h1>

<h3>
Xin chào:
${sessionScope.user.fullname}
</h3>

<hr>

<a href="logout">
    Đăng xuất
</a>

</body>
</html>