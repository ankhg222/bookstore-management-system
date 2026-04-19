<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Quản lý Sách</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <!-- Header Section -->
    <div class="row mb-4">
        <div class="col-12">
            <div class="card">
                <div class="card-body">
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h2 class="mb-1 text-primary">
                                <i class="fas fa-book me-2"></i>Quản lý Sách
                            </h2>
                            <p class="text-muted mb-0">Quản lý danh sách sách trong hệ thống</p>
                        </div>
                        <div>
                            <a href="?action=add" class="btn btn-success btn-lg">
                                <i class="fas fa-plus me-2"></i>Thêm sách mới
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Search Section -->
    <div class="row mb-4">
        <div class="col-12">
            <div class="card">
                <div class="card-body">
                    <form class="row g-2" method="get">
                        <div class="col-sm-4">
                            <div class="input-group">
                                <span class="input-group-text">
                                    <i class="fas fa-search"></i>
                                </span>
                                <input type="text" name="q" class="form-control" placeholder="Tìm theo tiêu đề/ISBN..." value="${param.q}">
                            </div>
                        </div>
                        <div class="col-sm-auto">
                            <button class="btn btn-outline-primary" type="submit">
                                <i class="fas fa-search me-1"></i>Tìm kiếm
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <!-- Books Table -->
    <div class="row">
        <div class="col-12">
            <div class="card">
                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead class="table-dark">
                                <tr>
                                    <th><i class="fas fa-hashtag me-1"></i>ID</th>
                                    <th><i class="fas fa-barcode me-1"></i>ISBN</th>
                                    <th><i class="fas fa-book me-1"></i>Tiêu đề</th>
                                    <th><i class="fas fa-building me-1"></i>Nhà xuất bản</th>
                                    <th><i class="fas fa-dollar-sign me-1"></i>Giá</th>
                                    <th><i class="fas fa-boxes me-1"></i>Số lượng</th>
                                    <th><i class="fas fa-calendar me-1"></i>Ngày xuất bản</th>
                                    <th><i class="fas fa-cogs me-1"></i>Thao tác</th>
                                </tr>
                            </thead>
            <tbody>
                <c:forEach var="book" items="${books}">
                    <tr>
                        <td>${book.bookId}</td>
                        <td>${book.isbn}</td>
                        <td class="fw-medium">${book.title}</td>
                        <td>${book.publisher}</td>
                        <td>${book.price}</td>
                        <td>${book.quantity}</td>
                        <td>${book.publishDate}</td>
                        <td>
                            <div class="btn-group" role="group">
                                <a href="?action=edit&id=${book.bookId}" class="btn btn-sm btn-primary">
                                    <i class="fas fa-edit me-1"></i>Sửa
                                </a>
                                <a href="?action=delete&id=${book.bookId}" class="btn btn-sm btn-outline-danger" 
                                   onclick="return confirm('Bạn có chắc muốn xóa sách này?')">
                                    <i class="fas fa-trash me-1"></i>Xóa
                                </a>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                
                            <c:if test="${empty books}">
                                <tr>
                                    <td colspan="8" class="text-center py-4">
                                        <div class="text-muted">
                                            <i class="fas fa-book-open fa-3x mb-3"></i>
                                            <p class="mb-0">Không có sách nào trong hệ thống</p>
                                        </div>
                                    </td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <!-- Pagination -->
    <c:if test="${totalPages > 1}">
        <div class="row mt-4">
            <div class="col-12">
                <nav aria-label="Page navigation">
                    <ul class="pagination justify-content-center">
                        <c:if test="${currentPage > 1}">
                            <li class="page-item">
                                <a class="page-link" href="?page=${currentPage - 1}">
                                    <i class="fas fa-chevron-left me-1"></i>Trước
                                </a>
                            </li>
                        </c:if>
                        
                        <c:forEach begin="1" end="${totalPages}" var="page">
                            <li class="page-item ${page == currentPage ? 'active' : ''}">
                                <a class="page-link" href="?page=${page}">${page}</a>
                            </li>
                        </c:forEach>
                        
                        <c:if test="${currentPage < totalPages}">
                            <li class="page-item">
                                <a class="page-link" href="?page=${currentPage + 1}">
                                    Sau<i class="fas fa-chevron-right ms-1"></i>
                                </a>
                            </li>
                        </c:if>
                    </ul>
                </nav>
            </div>
        </div>
    </c:if>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>