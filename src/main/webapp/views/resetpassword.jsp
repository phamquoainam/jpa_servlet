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
    <h2 class="text-center mb-4">Đặt lại mật khẩu</h2>
    <c:if test="${alert != null}">
        <div class="alert alert-danger">${alert}</div>
    </c:if>
    <form action="<c:url value='/resetpassword'/>" method="post">
        <input type="hidden" name="token" value="${token}">
        <div class="mb-3">
            <label for="password" class="form-label">Mật khẩu mới</label>
            <input type="password" class="form-control" id="password" name="password" required>
        </div>
        <div class="mb-3">
            <label for="confirmPassword" class="form-label">Xác nhận mật khẩu</label>
            <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" required>
        </div>
        <button type="submit" class="btn btn-primary w-100 mt-3">Đặt lại mật khẩu</button>
        <div class="text-center mt-3">
            <a href="<c:url value='/login'/>" class="text-decoration-none">Quay lại đăng nhập</a>
        </div>
    </form>
</div>
</body>
</html>
