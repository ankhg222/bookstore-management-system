package service;

import dao.AuthorDAO_23110236;
import model.Author_23110236;

import java.util.List;

public class AuthorService_23110236 {
    private AuthorDAO_23110236 authorDAO = new AuthorDAO_23110236();
    
    public List<Author_23110236> getAllAuthors() {
        return authorDAO.findAll();
    }
    
    public List<Author_23110236> getAuthorsWithPaging(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return authorDAO.findAllWithPaging(offset, pageSize);
    }
    
    public Author_23110236 getAuthorById(Integer id) {
        return authorDAO.findById(id);
    }
    
    public void saveAuthor(Author_23110236 author) {
        authorDAO.save(author);
    }
    
    public void deleteAuthor(Integer id) {
        authorDAO.delete(id);
    }
    
    public long getTotalAuthors() {
        return authorDAO.countAll();
    }
    
    public int getTotalPages(int pageSize) {
        long totalAuthors = getTotalAuthors();
        return (int) Math.ceil((double) totalAuthors / pageSize);
    }
}