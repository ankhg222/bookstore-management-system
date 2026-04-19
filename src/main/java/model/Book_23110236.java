package model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "books")
public class Book_23110236 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bookid")
    private Integer bookId;
    
    private Integer isbn;
    
    @Column(length = 200)
    private String title;
    
    @Column(length = 100)
    private String publisher;
    
    @Column(precision = 8, scale = 2)
    private BigDecimal price;
    
    @Lob
    private String description;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "publish_date")
    private Date publishDate;
    
    @Column(name = "cover_image", length = 100)
    private String coverImage;
    
    private Integer quantity;
    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Rating_23110236> ratings;
    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<BookAuthor_23110236> bookAuthors;

    public Book_23110236() {}

    // Getters and Setters
    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public Integer getIsbn() {
        return isbn;
    }

    public void setIsbn(Integer isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public List<Rating_23110236> getRatings() {
        return ratings;
    }

    public void setRatings(List<Rating_23110236> ratings) {
        this.ratings = ratings;
    }

    public List<BookAuthor_23110236> getBookAuthors() {
        return bookAuthors;
    }

    public void setBookAuthors(List<BookAuthor_23110236> bookAuthors) {
        this.bookAuthors = bookAuthors;
    }
}