<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="/views/layout/header_23110236.jsp"/>
    <div class="row">
        <div class="col-md-12">
            <nav aria-label="breadcrumb">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/home">Trang chủ</a></li>
                    <li class="breadcrumb-item"><a href="${pageContext.request.contextPath}/books">Sách</a></li>
                    <li class="breadcrumb-item active">${book.title}</li>
                </ol>
            </nav>
        </div>
    </div>

<div class="card shadow-sm mb-4">
        <div class="row g-0">
            <div class="col-md-3">
                <c:choose>
                    <c:when test="${not empty book.coverImage}">
                        <img src="${book.coverImage}" class="img-fluid" alt="${book.title}" 
                             style="width: 200px; height: 300px; object-fit: cover;">
                    </c:when>
                    <c:otherwise>
                        <div class="d-flex align-items-center justify-content-center bg-light" 
                             style="width: 200px; height: 300px;">
                            <span class="text-muted">No Image</span>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
            <div class="col-md-9">
                <div class="card-body">
                    <h3 class="card-title mb-3">${book.title}</h3>
                    <div class="card-text">
                        <p><strong>Mã ISBN:</strong> ${book.isbn}</p>
                        <p><strong>Tác giả:</strong> 
                            <c:forEach var="bookAuthor" items="${book.bookAuthors}" varStatus="status">
                                ${bookAuthor.author.authorName}<c:if test="${!status.last}">, </c:if>
                            </c:forEach>
                            <c:if test="${empty book.bookAuthors}">Chưa có thông tin</c:if>
                        </p>
                        <p><strong>Publisher:</strong> ${book.publisher}</p>
                        <p><strong>Publisher date:</strong> ${book.publishDate}</p>
                        <p><strong>Quantity:</strong> <span class="badge bg-secondary">${book.quantity}</span></p>
                        <p><strong>Reviews:</strong> <span class="badge bg-info text-dark">${ratings != null ? ratings.size() : 0}</span></p>
                        <c:if test="${not empty book.description}">
                            <p><strong>Mô tả:</strong></p>
                            <p>${book.description}</p>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Reviews Section -->
<div class="card shadow-sm">
        <div class="card-header">
            <h4>Reviews</h4>
        </div>
        <div class="card-body">
            <c:if test="${not empty ratings}">
                <c:forEach var="rating" items="${ratings}">
                    <div class="border-bottom pb-3 mb-3">
                        <strong>${rating.user.fullname}:</strong>
                        <c:if test="${rating.rating != null}">
                            <span class="badge bg-primary">${rating.rating}/5</span>
                        </c:if>
                        <p class="mt-2">${rating.reviewText}</p>
                    </div>
                </c:forEach>
            </c:if>
            
            <c:if test="${empty ratings}">
                <p class="text-muted">Chưa có đánh giá nào.</p>
            </c:if>
        </div>
    </div>

    <!-- Add Review Form -->
    <c:if test="${sessionScope.user != null}">
        <div class="card mt-4">
            <div class="card-header">
                <h5>Thêm đánh giá</h5>
            </div>
            <div class="card-body">
                <form method="post" action="${pageContext.request.contextPath}/book-detail">
                    <input type="hidden" name="bookId" value="${book.bookId}">
                    
                    <div class="mb-3">
                        <label for="rating" class="form-label">Đánh giá (1-5):</label>
                        <select class="form-select" id="rating" name="rating">
                            <option value="">Chọn đánh giá</option>
                            <option value="1">1 - Rất tệ</option>
                            <option value="2">2 - Tệ</option>
                            <option value="3">3 - Bình thường</option>
                            <option value="4">4 - Tốt</option>
                            <option value="5">5 - Rất tốt</option>
                        </select>
                    </div>
                    
                    <div class="mb-3">
                        <label for="reviewText" class="form-label">Nhận xét:</label>
                        <textarea class="form-control" id="reviewText" name="reviewText" rows="4" 
                                  placeholder="Viết nhận xét của bạn về cuốn sách này..."></textarea>
                    </div>
                    
                    <button type="submit" class="btn btn-primary">Submit</button>
                </form>
            </div>
        </div>
    </c:if>
    
    <c:if test="${sessionScope.user == null}">
        <div class="alert alert-info mt-4">
            <a href="${pageContext.request.contextPath}/login">Đăng nhập</a> để thêm đánh giá.
        </div>
    </c:if><jsp:include page="/views/layout/footer_23110236.jsp"/>
