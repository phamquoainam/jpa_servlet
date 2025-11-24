<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<form action="${pageContext.request.contextPath}/category/insert" 
      method="post" enctype="multipart/form-data">

  <label for="categoryname">Category name:</label><br>
  <input type="text" id="categoryname" name="categoryname"><br>

  <label for="images">Images:</label><br>

  <!-- Preview ảnh (mặc định avatar nếu chưa có) -->
  <c:choose>
      <c:when test="${not empty cate.images && fn:startsWith(cate.images,'http')}">
          <c:url value="${cate.images}" var="imgUrl"/>
      </c:when>
      <c:otherwise>
          <c:choose>
              <c:when test="${not empty cate.images}">
                  <c:url value="/image?fname=${cate.images}" var="imgUrl"/>
              </c:when>
              <c:otherwise>
                  <c:set var="imgUrl" value="/image?fname=avatar.png"/>
              </c:otherwise>
          </c:choose>
      </c:otherwise>
  </c:choose>

  <img id="imgPreview" src="${imgUrl}" style="height:150px;width:200px"/><br>

  <input type="file" id="images" name="images"><br>

  <label for="status">Status:</label><br>
  <input type="text" id="status" name="status"><br>

  <input type="submit" value="Submit">
</form>

<script>
    const input = document.getElementById("images");
    const preview = document.getElementById("imgPreview");

    input.addEventListener("change", function() {
        const file = this.files[0];
        if (file) {
            const reader = new FileReader();
            reader.onload = function(e) {
                preview.src = e.target.result; // live preview ảnh vừa chọn
            }
            reader.readAsDataURL(file);
        } else {
            // nếu không chọn file mới, giữ ảnh mặc định
            preview.src = "${imgUrl}";
        }
    });
</script>
