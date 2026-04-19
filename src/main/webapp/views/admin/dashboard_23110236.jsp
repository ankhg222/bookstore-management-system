<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Dashboard Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .stats-card {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border-radius: 15px;
            border: none;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        }
        .stats-card .card-body {
            padding: 1.5rem;
        }
        .stats-card i {
            font-size: 2.5rem;
            opacity: 0.8;
        }
        .card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        }
        .btn {
            border-radius: 8px;
        }
    </style>
</head>
<body>
    <div class="container-fluid">
        <!-- Welcome Section -->
        <div class="row mb-4">
            <div class="col-12">
                <div class="card">
                    <div class="card-body text-center py-4">
                        <h1 class="display-6 text-primary mb-3">
                            <i class="fas fa-tachometer-alt me-3"></i>Dashboard Quản trị
                        </h1>
                        <p class="lead text-muted">Chào mừng bạn đến với hệ thống quản trị Bookstore</p>
                        <p class="text-muted">Quản lý sách và tác giả một cách hiệu quả</p>
                    </div>
                </div>
            </div>
        </div>

        <!-- Statistics Cards -->
        <div class="row mb-4">
            <div class="col-md-6 col-lg-3 mb-3">
                <div class="card stats-card">
                    <div class="card-body text-center">
                        <i class="fas fa-book mb-3"></i>
                        <h3 class="mb-1">${totalBooks != null ? totalBooks : 0}</h3>
                        <p class="mb-0">Tổng số sách</p>
                    </div>
                </div>
            </div>
            <div class="col-md-6 col-lg-3 mb-3">
                <div class="card stats-card">
                    <div class="card-body text-center">
                        <i class="fas fa-user-edit mb-3"></i>
                        <h3 class="mb-1">${totalAuthors != null ? totalAuthors : 0}</h3>
                        <p class="mb-0">Tổng số tác giả</p>
                    </div>
                </div>
            </div>
            <div class="col-md-6 col-lg-3 mb-3">
                <div class="card stats-card">
                    <div class="card-body text-center">
                        <i class="fas fa-users mb-3"></i>
                        <h3 class="mb-1">${totalUsers != null ? totalUsers : 0}</h3>
                        <p class="mb-0">Tổng số người dùng</p>
                    </div>
                </div>
            </div>
            <div class="col-md-6 col-lg-3 mb-3">
                <div class="card stats-card">
                    <div class="card-body text-center">
                        <i class="fas fa-star mb-3"></i>
                        <h3 class="mb-1">${totalRatings != null ? totalRatings : 0}</h3>
                        <p class="mb-0">Tổng số đánh giá</p>
                    </div>
                </div>
            </div>
        </div>

        <!-- Quick Actions -->
        <div class="row mb-4">
            <div class="col-12">
                <div class="card">
                    <div class="card-header">
                        <h5 class="mb-0">
                            <i class="fas fa-bolt me-2"></i>Thao tác nhanh
                        </h5>
                    </div>
                    <div class="card-body">
                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <div class="d-grid">
                                    <a href="${pageContext.request.contextPath}/admin/books?action=add" 
                                       class="btn btn-success btn-lg">
                                        <i class="fas fa-plus me-2"></i>Thêm sách mới
                                    </a>
                                </div>
                            </div>
                            <div class="col-md-6 mb-3">
                                <div class="d-grid">
                                    <a href="${pageContext.request.contextPath}/admin/authors?action=add" 
                                       class="btn btn-primary btn-lg">
                                        <i class="fas fa-user-plus me-2"></i>Thêm tác giả mới
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Management Links -->
        <div class="row">
            <div class="col-md-6 mb-4">
                <div class="card h-100">
                    <div class="card-header bg-primary text-white">
                        <h5 class="mb-0">
                            <i class="fas fa-book me-2"></i>Quản lý Sách
                        </h5>
                    </div>
                    <div class="card-body">
                        <p class="card-text">Quản lý danh sách sách, thêm, sửa, xóa thông tin sách trong hệ thống.</p>
                        <div class="d-grid">
                            <a href="${pageContext.request.contextPath}/admin/books" 
                               class="btn btn-outline-primary">
                                <i class="fas fa-arrow-right me-2"></i>Vào quản lý sách
                            </a>
                        </div>
                    </div>
                </div>
            </div>
            <div class="col-md-6 mb-4">
                <div class="card h-100">
                    <div class="card-header bg-info text-white">
                        <h5 class="mb-0">
                            <i class="fas fa-user-edit me-2"></i>Quản lý Tác giả
                        </h5>
                    </div>
                    <div class="card-body">
                        <p class="card-text">Quản lý danh sách tác giả, thêm, sửa, xóa thông tin tác giả trong hệ thống.</p>
                        <div class="d-grid">
                            <a href="${pageContext.request.contextPath}/admin/authors" 
                               class="btn btn-outline-info">
                                <i class="fas fa-arrow-right me-2"></i>Vào quản lý tác giả
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
