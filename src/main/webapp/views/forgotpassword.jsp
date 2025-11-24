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
    <h2 class="text-center mb-4">Quên mật khẩu</h2>
    <c:if test="${alert != null}">
        <div class="alert alert-info">${alert}</div>
    </c:if>
    <form action="<c:url value='${pageContext.request.contextPath}/forgotpassword'/>" method="post">
        <div class="mb-3">
            <label for="email" class="form-label">Email đăng ký</label>
            <input type="email" class="form-control" id="email" name="email" required>
        </div>
        <button type="submit" class="btn btn-warning w-100 mt-3">Gửi link reset</button>
        <div class="text-center mt-3">
            <a href="<c:url value='/login'/>" class="text-decoration-none">Quay lại đăng nhập</a>
        </div>
    </form>
</div>
</body>
</html>
