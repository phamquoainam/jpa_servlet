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
.simple-form { max-width: 400px; margin: 5rem auto; padding: 2rem; border: 1px solid #ddd; border-radius: 8px; }
</style>
</head>
<body>
<div class="simple-form">
    <h2 class="text-center mb-4">Đăng ký tài khoản</h2>
    <c:if test="${alert != null}">
        <div class="alert alert-danger">${alert}</div>
    </c:if>
    <form action="<c:url value='/register'/>" method="post">
        <div class="mb-3">
            <label for="username" class="form-label">Tài khoản</label>
            <input type="text" class="form-control" id="username" name="username" required>
        </div>
        <div class="mb-3">
            <label for="email" class="form-label">Email</label>
            <input type="email" class="form-control" id="email" name="email" required>
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">Mật khẩu</label>
            <input type="password" class="form-control" id="password" name="password" required>
        </div>
        <button type="submit" class="btn btn-success w-100 mt-3">Đăng ký</button>
        <div class="text-center mt-3">
            <span class="text-muted">Đã có tài khoản?</span>
            <a href="<c:url value='/login'/>" class="text-decoration-none">Đăng nhập ngay</a>
        </div>
    </form>
</div>
</body>
</html>
