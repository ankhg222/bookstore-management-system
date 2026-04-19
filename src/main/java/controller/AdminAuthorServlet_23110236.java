package controller;

import service.AuthorService_23110236;
import model.Author_23110236;
import model.User_23110236;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

public class AdminAuthorServlet_23110236 extends HttpServlet {
    private AuthorService_23110236 authorService = new AuthorService_23110236();
    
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
            deleteAuthor(request, response);
        } else if ("add".equals(action)) {
            showAddForm(request, response);
        } else {
            listAuthors(request, response);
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
            saveAuthor(request, response);
        } else if ("update".equals(action)) {
            updateAuthor(request, response);
        }
    }
    
    private void listAuthors(HttpServletRequest request, HttpServletResponse response)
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
        
        List<Author_23110236> authors = authorService.getAuthorsWithPaging(page, pageSize);
        int totalPages = authorService.getTotalPages(pageSize);
        
        request.setAttribute("authors", authors);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        
        request.getRequestDispatcher("/views/admin/author-list_23110236.jsp").forward(request, response);
    }
    
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/admin/author-form_23110236.jsp").forward(request, response);
    }
    
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Integer id = Integer.parseInt(idParam);
                Author_23110236 author = authorService.getAuthorById(id);
                request.setAttribute("author", author);
                request.getRequestDispatcher("/views/admin/author-form_23110236.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendRedirect(request.getContextPath() + "/admin/authors");
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/admin/authors");
        }
    }
    
    private void saveAuthor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Author_23110236 author = new Author_23110236();
        populateAuthorFromRequest(request, author);
        
        authorService.saveAuthor(author);
        response.sendRedirect(request.getContextPath() + "/admin/authors");
    }
    
    private void updateAuthor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Integer id = Integer.parseInt(idParam);
                Author_23110236 author = authorService.getAuthorById(id);
                if (author != null) {
                    populateAuthorFromRequest(request, author);
                    authorService.saveAuthor(author);
                }
            } catch (NumberFormatException e) {
                // Handle error
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/authors");
    }
    
    private void deleteAuthor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                Integer id = Integer.parseInt(idParam);
                authorService.deleteAuthor(id);
            } catch (NumberFormatException e) {
                // Handle error
            }
        }
        
        response.sendRedirect(request.getContextPath() + "/admin/authors");
    }
    
    private void populateAuthorFromRequest(HttpServletRequest request, Author_23110236 author) {
        String authorName = request.getParameter("authorName");
        String dateOfBirth = request.getParameter("dateOfBirth");
        
        author.setAuthorName(authorName);
        
        if (dateOfBirth != null && !dateOfBirth.isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                author.setDateOfBirth(sdf.parse(dateOfBirth));
            } catch (ParseException e) {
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