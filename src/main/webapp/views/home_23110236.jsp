<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="/views/layout/header_23110236.jsp"/>
    <div class="jumbotron bg-primary text-white p-5 rounded">
        <h1 class="display-4">Chào mừng đến với Bookstore!</h1>
        <p class="lead">Khám phá thế giới sách phong phú với hàng ngàn đầu sách hay.</p>
        <a class="btn btn-light btn-lg" href="${pageContext.request.contextPath}/books" role="button">Xem sách</a>
    </div>

    <div class="row mt-5">
        <div class="col-12">
            <h2>Sách mới nhất</h2>
            <div class="row">
                <c:forEach var="book" items="${recentBooks}">
                    <div class="col-md-4 col-lg-2 mb-4">
                        <div class="card h-100">
                            <c:choose>
                                <c:when test="${not empty book.coverImage}">
                                    <img src="${book.coverImage}" class="card-img-top book-cover" alt="${book.title}">
                                </c:when>
                                <c:otherwise>
                                    <div class="card-img-top book-cover d-flex align-items-center justify-content-center bg-light">
                                        <span class="text-muted">No Image</span>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                            <div class="card-body d-flex flex-column">
                                <h6 class="card-title">
                                    <a href="${pageContext.request.contextPath}/book-detail?id=${book.bookId}" 
                                       class="text-decoration-none">${book.title}</a>
                                </h6>
                                <p class="card-text small text-muted flex-grow-1">
                                    <strong>ISBN:</strong> ${book.isbn}<br>
                                    <strong>Nhà xuất bản:</strong> ${book.publisher}<br>
                                    <strong>Số lượng:</strong> ${book.quantity}
                                </p>
                            </div>
                        </div>
                    </div>
                </c:forEach>
                
                <c:if test="${empty recentBooks}">
                    <div class="col-12">
                        <div class="alert alert-info">
                            Chưa có sách nào trong hệ thống.
                        </div>
                    </div>
                </c:if>
            </div>
        </div>
    </div><jsp:include page="/views/layout/footer_23110236.jsp"/>
