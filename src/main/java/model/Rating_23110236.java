package model;

import jakarta.persistence.*;

@Entity
@Table(name = "rating")
@IdClass(RatingId_23110236.class)
public class Rating_23110236 {
    @Id
    @Column(name = "userid")
    private Integer userId;
    
    @Id
    @Column(name = "bookid")
    private Integer bookId;
    
    private Byte rating;
    
    @Lob
    @Column(name = "review_text")
    private String reviewText;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userid", insertable = false, updatable = false)
    private User_23110236 user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bookid", insertable = false, updatable = false)
    private Book_23110236 book;

    public Rating_23110236() {}

    public Rating_23110236(Integer userId, Integer bookId) {
        this.userId = userId;
        this.bookId = bookId;
    }

    // Getters and Setters
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public Byte getRating() {
        return rating;
    }

    public void setRating(Byte rating) {
        this.rating = rating;
    }

    public String getReviewText() {
        return reviewText;
    }

    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    public User_23110236 getUser() {
        return user;
    }

    public void setUser(User_23110236 user) {
        this.user = user;
    }

    public Book_23110236 getBook() {
        return book;
    }

    public void setBook(Book_23110236 book) {
        this.book = book;
    }
}