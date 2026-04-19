<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html>
<head>
    <title>${book != null ? 'Sửa' : 'Thêm'} Sách</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>${book != null ? 'Sửa' : 'Thêm'} Sách</h2>
        <a href="${pageContext.request.contextPath}/admin/books" class="btn btn-secondary">Quay lại</a>
    </div>

    <div class="row">
        <div class="col-md-8">
            <form method="post" action="${pageContext.request.contextPath}/admin/books">
                <c:if test="${book != null}">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="id" value="${book.bookId}">
                </c:if>
                <c:if test="${book == null}">
                    <input type="hidden" name="action" value="save">
                </c:if>
                
                <div class="mb-3">
                    <label for="isbn" class="form-label">ISBN:</label>
                    <input type="number" class="form-control" id="isbn" name="isbn" 
                           value="${book != null ? book.isbn : ''}" required>
                </div>
                
                <div class="mb-3">
                    <label for="title" class="form-label">Tiêu đề:</label>
                    <input type="text" class="form-control" id="title" name="title" 
                           value="${book != null ? book.title : ''}" required>
                </div>
                
                <div class="mb-3">
                    <label for="publisher" class="form-label">Nhà xuất bản:</label>
                    <input type="text" class="form-control" id="publisher" name="publisher" 
                           value="${book != null ? book.publisher : ''}" required>
                </div>
                
                <div class="mb-3">
                    <label for="price" class="form-label">Giá:</label>
                    <input type="number" step="0.01" class="form-control" id="price" name="price" 
                           value="${book != null ? book.price : ''}" required>
                </div>
                
                <div class="mb-3">
                    <label for="description" class="form-label">Mô tả:</label>
                    <textarea class="form-control" id="description" name="description" rows="5">${book != null ? book.description : ''}</textarea>
                </div>
                
                <div class="mb-3">
                    <label for="publishDate" class="form-label">Ngày xuất bản:</label>
                    <input type="date" class="form-control" id="publishDate" name="publishDate" 
                           value="${book != null ? book.publishDate : ''}">
                </div>
                
                <div class="mb-3">
                    <label for="coverImage" class="form-label">Ảnh bìa (URL):</label>
                    <input type="url" class="form-control" id="coverImage" name="coverImage" 
                           value="${book != null ? book.coverImage : ''}">
                </div>
                
                <div class="mb-3">
                    <label for="quantity" class="form-label">Số lượng:</label>
                    <input type="number" class="form-control" id="quantity" name="quantity" 
                           value="${book != null ? book.quantity : 0}" required>
                </div>
                
                <button type="submit" class="btn btn-primary">
                    ${book != null ? 'Cập nhật' : 'Thêm mới'}
                </button>
                <a href="${pageContext.request.contextPath}/admin/books" class="btn btn-secondary">Hủy</a>
            </form>
        </div>
    </div>
</body>
</html>