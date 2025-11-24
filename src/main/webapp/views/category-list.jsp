<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manager Category List</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Danh sách Category</h2>
    <a class="btn btn-success mb-3" href="${pageContext.request.contextPath}/category/add">Add Category</a>
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>STT</th>
                <th>Images</th>
                <th>CategoryID</th>
                <th>CategoryName</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${listcate}" var="cate" varStatus="STT">
                <tr>
                    <td>${STT.index + 1}</td>
                    <td>
                        <c:choose>
                            <c:when test="${cate.images.substring(0,5) != 'http'}">
                                <c:url value="/image?fname=${cate.images}" var="imgUrl"/>
                            </c:when>
                            <c:otherwise>
                                <c:url value="${cate.images}" var="imgUrl"/>
                            </c:otherwise>
                        </c:choose>
                        <img src="${imgUrl}" height="100" width="150"/>
                    </td>
                    <td>${cate.categoryId}</td>
                    <td>${cate.categoryname}</td>
                    <td>
                        <c:choose>
                            <c:when test="${cate.status == 1}">Hoạt động</c:when>
                            <c:otherwise>Khóa</c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a class="btn btn-primary btn-sm" href="<c:url value='/category/edit?id=${cate.categoryId}'/>">Sửa</a>
                        <a class="btn btn-danger btn-sm" href="<c:url value='/category/delete?id=${cate.categoryId}'/>" onclick="return confirm('Bạn có chắc muốn xóa?')">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
