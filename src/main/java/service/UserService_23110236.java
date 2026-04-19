package service;

import dao.UserDAO_23110236;
import model.User_23110236;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

public class UserService_23110236 {
    private UserDAO_23110236 userDAO = new UserDAO_23110236();
    
    public User_23110236 login(String email, String password) {
        String hashedPassword = hashPassword(password);
        User_23110236 user = userDAO.findByEmailAndPassword(email, hashedPassword);
        if (user != null) {
            userDAO.updateLastLogin(user.getId());
        }
        return user;
    }
    
    public boolean register(User_23110236 user) {
        // Check if email already exists
        if (userDAO.findByEmail(user.getEmail()) != null) {
            return false;
        }
        
        // Hash password
        user.setPasswd(hashPassword(user.getPasswd()));
        
        // Set default values
        if (user.getIsAdmin() == null) {
            user.setIsAdmin(false);
        }
        
        userDAO.save(user);
        return true;
    }
    
    public List<User_23110236> getAllUsers() {
        return userDAO.findAll();
    }
    
    public User_23110236 findByEmail(String email) {
        return userDAO.findByEmail(email);
    }
    
    public long getTotalUsers() {
        return userDAO.countAll();
    }
    
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashInBytes = md.digest(password.getBytes());
            
            // Convert bytes to hexadecimal format
            StringBuilder sb = new StringBuilder();
            for (byte b : hashInBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}