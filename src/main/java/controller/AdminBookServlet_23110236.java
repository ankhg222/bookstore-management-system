package controller;

import service.BookService_23110236;
import model.Book_23110236;
import model.User_23110236;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AdminBookServlet_23110236 extends HttpServlet {
    private BookService_23110236 bookService = new BookService_23110236();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Check admin permission
        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("edit".equals(action)) {
            showEditForm(request, response);
        } else if ("delete".equals(action)) {
            deleteBook(request, response);
        } else if ("add".equals(action)) {
            showAddForm(request, response);
        } else {
            listBooks(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Check admin permission
        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        
        String action = request.getParameter("action");
        
        if ("save".equals(action)) {
            saveBook(request, response);
        } else if ("update".equals(action)) {
            updateBook(request, response);
        }
    }
    
    private void listBooks(HttpServletRequest request, HttpServletResponse response)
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
        int totalPages = bookService.getTotalPages(pageSize);
        
        request.setAttribute("books", books);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        
        request.getRequestDispatcher("/views/admin/book-list_23110236.jsp").forward(request, response);
    }
    
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/admin/book-form_23110236.jsp").forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Integer id = Integer.parseInt(idParam);
                Book_23110236 book = bookService.getBookById(id);
                request.setAttribute("book", book);
                request.getRequestDispatcher("/views/admin/book-form_23110236.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/admin/books");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/books");
        }
    }
    
    private void saveBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Book_23110236 book = new Book_23110236();
        populateBookFromRequest(request, book);
        
        bookService.saveBook(book);
        response.sendRedirect(request.getContextPath() + "/admin/books");
    }
    
    private void updateBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Integer id = Integer.parseInt(idParam);
                Book_23110236 book = bookService.getBookById(id);
                if (book != null) {
                    populateBookFromRequest(request, book);
                    bookService.saveBook(book);
                }
            } catch (NumberFormatException e) {
                // Handle error
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/books");
    }
    
    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Integer id = Integer.parseInt(idParam);
                bookService.deleteBook(id);
            } catch (NumberFormatException e) {
                // Handle error
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/books");
    }
    
    private void populateBookFromRequest(HttpServletRequest request, Book_23110236 book) {
        String isbn = request.getParameter("isbn");
        String title = request.getParameter("title");
        String publisher = request.getParameter("publisher");
        String price = request.getParameter("price");
        String description = request.getParameter("description");
        String publishDate = request.getParameter("publishDate");
        String coverImage = request.getParameter("coverImage");
        String quantity = request.getParameter("quantity");
        
        if (isbn != null && !isbn.isEmpty()) {
            try {
                book.setIsbn(Integer.parseInt(isbn));
            } catch (NumberFormatException e) {
                // Handle error
            }
        }
        
        book.setTitle(title);
        book.setPublisher(publisher);
        
        if (price != null && !price.isEmpty()) {
            try {
                book.setPrice(new BigDecimal(price));
            } catch (NumberFormatException e) {
                // Handle error
            }
        }
        
        book.setDescription(description);
        
        if (publishDate != null && !publishDate.isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                book.setPublishDate(sdf.parse(publishDate));
            } catch (ParseException e) {
                // Handle error
            }
        }
        
        book.setCoverImage(coverImage);
        
        if (quantity != null && !quantity.isEmpty()) {
            try {
                book.setQuantity(Integer.parseInt(quantity));
            } catch (NumberFormatException e) {
                // Handle error
            }
        }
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