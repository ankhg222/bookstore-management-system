package controller;

import service.BookService_23110236;
import model.Book_23110236;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class HomeServlet_23110236 extends HttpServlet {
    private BookService_23110236 bookService = new BookService_23110236();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Get recent books for homepage
        List<Book_23110236> recentBooks = bookService.getBooksWithPaging(1, 6);
        request.setAttribute("recentBooks", recentBooks);
        
        request.getRequestDispatcher("/views/home_23110236.jsp").forward(request, response);
    }
}