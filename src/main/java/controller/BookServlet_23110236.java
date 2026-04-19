package controller;

import service.BookService_23110236;
import model.Book_23110236;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class BookServlet_23110236 extends HttpServlet {
    private BookService_23110236 bookService = new BookService_23110236();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int page = 1;
        int pageSize = 10;
        
        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try {
                page = Integer.parseInt(pageParam);
                if (page < 1) page = 1;
            } catch (NumberFormatException e) {
                page = 1;
            }
        }
        
        List<Book_23110236> books = bookService.getBooksWithPaging(page, pageSize);
        java.util.List<Integer> ids = new java.util.ArrayList<>();
        for (Book_23110236 b : books) ids.add(b.getBookId());
        java.util.Map<Integer, Long> ratingCounts = bookService.getRatingCounts(ids);
        int totalPages = bookService.getTotalPages(pageSize);
        
        request.setAttribute("books", books);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("ratingCounts", ratingCounts);
        
        request.getRequestDispatcher("/views/books_23110236.jsp").forward(request, response);
    }
}