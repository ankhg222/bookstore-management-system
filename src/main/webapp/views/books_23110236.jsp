<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="/views/layout/header_23110236.jsp"/>
<div class="hero">
    <h2 class="mb-1">Danh sách sách</h2>
    <p class="mb-0">Khám phá và chọn những cuốn sách yêu thích.</p>
    
</div>

<div class="row row-cols-1 row-cols-sm-2 row-cols-md-3 row-cols-lg-4 g-4">
    <c:forEach var="book" items="${books}">
        <div class="col">
            <div class="card h-100 shadow-sm">
                <c:choose>
                    <c:when test="${not empty book.coverImage}">
                        <img src="${book.coverImage}" class="card-img-top" alt="${book.title}" style="height:220px; object-fit:cover;">
                    </c:when>
                    <c:otherwise>
                        <div class="card-img-top d-flex align-items-center justify-content-center bg-light" style="height:220px;">
                            <span class="text-muted">No Image</span>
                        </div>
                    </c:otherwise>
                </c:choose>
                <div class="card-body d-flex flex-column">
                    <h6 class="card-title mb-2">
                        <a href="${pageContext.request.contextPath}/book-detail?id=${book.bookId}" class="text-decoration-none">${book.title}</a>
                    </h6>
                    <div class="small text-muted mb-3">
                        <div><strong>ISBN:</strong> ${book.isbn}</div>
                        <div><strong>NXB:</strong> ${book.publisher}</div>
                        <div><strong>Ngày XB:</strong> ${book.publishDate}</div>
                        <div><strong>Tác giả:</strong>
                            <c:forEach var="bookAuthor" items="${book.bookAuthors}" varStatus="status">
                                ${bookAuthor.author.authorName}<c:if test="${!status.last}">, </c:if>
                            </c:forEach>
                            <c:if test="${empty book.bookAuthors}">Chưa có</c:if>
                        </div>
                    </div>
                    <div class="mt-auto d-flex justify-content-between align-items-center">
                        <span class="badge bg-secondary">SL: ${book.quantity}</span>
                        <span class="text-muted small">Review: ${ratingCounts[book.bookId] != null ? ratingCounts[book.bookId] : 0}</span>
                    </div>
                </div>
            </div>
        </div>
    </c:forEach>

    <c:if test="${empty books}">
        <div class="col-12">
            <div class="alert alert-info">Không có sách nào trong hệ thống.</div>
        </div>
    </c:if>
</div>

    <!-- Pagination -->
    <c:if test="${totalPages > 1}">
        <nav aria-label="Page navigation">
            <ul class="pagination justify-content-center">
                <c:if test="${currentPage > 1}">
                    <li class="page-item">
                        <a class="page-link" href="?page=${currentPage - 1}">Previous</a>
                    </li>
                </c:if>
                
                <c:forEach begin="1" end="${totalPages}" var="page">
                    <li class="page-item ${page == currentPage ? 'active' : ''}">
                        <a class="page-link" href="?page=${page}">${page}</a>
                    </li>
                </c:forEach>
                
                <c:if test="${currentPage < totalPages}">
                    <li class="page-item">
                        <a class="page-link" href="?page=${currentPage + 1}">Next</a>
                    </li>
                </c:if>
            </ul>
        </nav>
    </c:if><jsp:include page="/views/layout/footer_23110236.jsp"/>
