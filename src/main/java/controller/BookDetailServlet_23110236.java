package controller;

import service.BookService_23110236;
import model.Book_23110236;
import model.Rating_23110236;
import model.User_23110236;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class BookDetailServlet_23110236 extends HttpServlet {
    private BookService_23110236 bookService = new BookService_23110236();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String bookIdParam = request.getParameter("id");
        if (bookIdParam == null || bookIdParam.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/books");
            return;
        }
        
        try {
            Integer bookId = Integer.parseInt(bookIdParam);
            Book_23110236 book = bookService.getBookByIdWithAuthors(bookId);
            
            if (book == null) {
                response.sendRedirect(request.getContextPath() + "/books");
                return;
            }
            
            List<Rating_23110236> ratings = bookService.getRatingsByBookId(bookId);
            
            request.setAttribute("book", book);
            request.setAttribute("ratings", ratings);
            
            request.getRequestDispatcher("/views/book-detail_23110236.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/books");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        User_23110236 user = (User_23110236) session.getAttribute("user");
        
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String bookIdParam = request.getParameter("bookId");
        String ratingParam = request.getParameter("rating");
        String reviewText = request.getParameter("reviewText");
        
        try {
            Integer bookId = Integer.parseInt(bookIdParam);
            Byte rating = null;
            
            if (ratingParam != null && !ratingParam.isEmpty()) {
                rating = Byte.parseByte(ratingParam);
            }
            
            bookService.addReview(user.getId(), bookId, rating, reviewText);
            
            response.sendRedirect(request.getContextPath() + "/book-detail?id=" + bookId);
            
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/books");
        }
    }
}