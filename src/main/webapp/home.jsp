<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
.simple-form {
    max-width: 500px;
    margin: 5rem auto;
    padding: 2rem;
    border: 1px solid #ddd;
    border-radius: 8px;
    text-align: center;
}
</style>
</head>
<body>
<div class="simple-form">
    <h2 class="mb-4">Chào mừng đến với hệ thống</h2>

    <p><a href="<c:url value='/login'/>" class="btn btn-primary mb-2 w-100">Đăng nhập</a></p>
    <p><a href="<c:url value='/register'/>" class="btn btn-success mb-2 w-100">Đăng ký</a></p>

</div>
</body>
</html>
