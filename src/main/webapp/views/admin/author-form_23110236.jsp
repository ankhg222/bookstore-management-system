<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head>
    <title>${author != null ? 'Sửa' : 'Thêm'} Tác giả</title>
</head>
<body>
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>${author != null ? 'Sửa' : 'Thêm'} Tác giả</h2>
        <a href="${pageContext.request.contextPath}/admin/authors" class="btn btn-secondary">Quay lại</a>
    </div>

    <div class="row">
        <div class="col-md-6">
            <form method="post" action="${pageContext.request.contextPath}/admin/authors">
                <c:if test="${author != null}">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="${author.authorId}">
                </c:if>
                <c:if test="${author == null}">
                    <input type="hidden" name="action" value="save">
                </c:if>
                
                <div class="mb-3">
                    <label for="authorName" class="form-label">Tên tác giả:</label>
                    <input type="text" class="form-control" id="authorName" name="authorName" 
                           value="${author != null ? author.authorName : ''}" required>
                </div>
                
                <div class="mb-3">
                    <label for="dateOfBirth" class="form-label">Ngày sinh:</label>
                    <input type="date" class="form-control" id="dateOfBirth" name="dateOfBirth" 
                           value="${author != null ? author.dateOfBirth : ''}">
                </div>
                
                <button type="submit" class="btn btn-primary">
                    ${author != null ? 'Cập nhật' : 'Thêm mới'}
                </button>
                <a href="${pageContext.request.contextPath}/admin/authors" class="btn btn-secondary">Hủy</a>
            </form>
        </div>
    </div>
</body>
</html>