package controller;

import service.BookService_23110236;
import service.AuthorService_23110236;
import service.UserService_23110236;
import model.User_23110236;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class AdminDashboardServlet_23110236 extends HttpServlet {
    private BookService_23110236 bookService = new BookService_23110236();
    private AuthorService_23110236 authorService = new AuthorService_23110236();
    private UserService_23110236 userService = new UserService_23110236();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Check admin permission
        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        try {
            // Get statistics
            long totalBooks = bookService.getTotalBooks();
            long totalAuthors = authorService.getTotalAuthors();
            long totalUsers = userService.getTotalUsers();
            long totalRatings = bookService.getTotalRatings();
            
            // Set attributes
            request.setAttribute("totalBooks", totalBooks);
            request.setAttribute("totalAuthors", totalAuthors);
            request.setAttribute("totalUsers", totalUsers);
            request.setAttribute("totalRatings", totalRatings);
        } catch (Exception e) {
            // Set default values if there's an error
            request.setAttribute("totalBooks", 0);
            request.setAttribute("totalAuthors", 0);
            request.setAttribute("totalUsers", 0);
            request.setAttribute("totalRatings", 0);
        }
        
        request.getRequestDispatcher("/views/admin/dashboard_23110236.jsp").forward(request, response);
    }
    
    private boolean isAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            User_23110236 user = (User_23110236) session.getAttribute("user");
            return user != null && user.getIsAdmin() != null && user.getIsAdmin();
        }
        return false;
    }
}
