package controller;

import service.UserService_23110236;
import model.User_23110236;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class RegisterServlet_23110236 extends HttpServlet {
    private UserService_23110236 userService = new UserService_23110236();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/register_23110236.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String fullname = request.getParameter("fullname");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        
        // Validate input
        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Mật khẩu xác nhận không khớp!");
            request.getRequestDispatcher("/views/register_23110236.jsp").forward(request, response);
            return;
        }
        
        User_23110236 user = new User_23110236();
        user.setEmail(email);
        user.setFullname(fullname);
        try {
            user.setPhone(Integer.parseInt(phone));
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Số điện thoại không hợp lệ!");
            request.getRequestDispatcher("/views/register_23110236.jsp").forward(request, response);
            return;
        }
        user.setPasswd(password);
        user.setIsAdmin(false);
        
        boolean success = userService.register(user);
        
        if (success) {
            request.setAttribute("success", "Đăng ký thành công! Vui lòng đăng nhập.");
            request.getRequestDispatcher("/views/login_23110236.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Email đã tồn tại!");
            request.getRequestDispatcher("/views/register_23110236.jsp").forward(request, response);
        }
    }
}