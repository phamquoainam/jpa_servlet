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
    <h2 class="text-center mb-4">Đăng nhập tài khoản</h2>
    <c:if test="${alert != null}">
        <div class="alert alert-danger">${alert}</div>
    </c:if>
    <form action="<c:url value='/login'/>" method="post">
        <div class="mb-3">
            <label for="username" class="form-label">Tài khoản</label>
            <input type="text" class="form-control" id="username" name="username" required>
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">Mật khẩu</label>
            <input type="password" class="form-control" id="password" name="password" required>
        </div>
        <div class="d-flex justify-content-between align-items-center mb-3">
            <div class="form-check">
                <input class="form-check-input" type="checkbox" id="remember" name="remember">
                <label class="form-check-label" for="remember">Ghi nhớ mật khẩu</label>
            </div>
            <a href="<c:url value='/forgotpassword'/>" class="text-decoration-none">Quên mật khẩu?</a>
        </div>
        <button type="submit" class="btn btn-primary w-100 mt-3">Đăng nhập</button>
        <div class="text-center mt-3">
            <span class="text-muted">Chưa có tài khoản?</span>
            <a href="<c:url value='/register'/>" class="text-decoration-none">Đăng ký ngay</a>
        </div>
    </form>
</div>
</body>
</html>
