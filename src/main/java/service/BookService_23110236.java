package service;

import dao.BookDAO_23110236;
import dao.RatingDAO_23110236;
import model.Book_23110236;
import model.Rating_23110236;

import java.util.List;

public class BookService_23110236 {
    private BookDAO_23110236 bookDAO = new BookDAO_23110236();
    private RatingDAO_23110236 ratingDAO = new RatingDAO_23110236();
    
    public List<Book_23110236> getAllBooks() {
        return bookDAO.findAll();
    }
    
    public List<Book_23110236> getBooksWithPaging(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return bookDAO.findAllWithPaging(offset, pageSize);
    }

    public java.util.Map<Integer, Long> getRatingCounts(java.util.List<Integer> bookIds) {
        return bookDAO.findRatingCountsByBookIds(bookIds);
    }
    
    public Book_23110236 getBookById(Integer id) {
        return bookDAO.findById(id);
    }
    
    public Book_23110236 getBookByIdWithAuthors(Integer id) {
        return bookDAO.findByIdWithAuthors(id);
    }
    
    public List<Rating_23110236> getRatingsByBookId(Integer bookId) {
        return bookDAO.findRatingsByBookId(bookId);
    }
    
    public void saveBook(Book_23110236 book) {
        bookDAO.save(book);
    }
    
    public void deleteBook(Integer id) {
        bookDAO.delete(id);
    }
    
    public void addReview(Integer userId, Integer bookId, Byte rating, String reviewText) {
        Rating_23110236 review = new Rating_23110236(userId, bookId);
        review.setRating(rating);
        review.setReviewText(reviewText);
        ratingDAO.save(review);
    }
    
    public long getTotalBooks() {
        return bookDAO.countAll();
    }
    
    public int getTotalPages(int pageSize) {
        long totalBooks = getTotalBooks();
        return (int) Math.ceil((double) totalBooks / pageSize);
    }
    
    public long getTotalRatings() {
        return ratingDAO.countAll();
    }
}