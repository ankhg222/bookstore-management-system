package model;

import jakarta.persistence.*;

@Entity
@Table(name = "book_author")
@IdClass(BookAuthorId_23110236.class)
public class BookAuthor_23110236 {
    @Id
    @Column(name = "bookid")
    private Integer bookId;
    
    @Id
    @Column(name = "author_id")
    private Integer authorId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bookid", insertable = false, updatable = false)
    private Book_23110236 book;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", insertable = false, updatable = false)
    private Author_23110236 author;

    public BookAuthor_23110236() {}

    public BookAuthor_23110236(Integer bookId, Integer authorId) {
        this.bookId = bookId;
        this.authorId = authorId;
    }

    // Getters and Setters
    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public Integer getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Integer authorId) {
        this.authorId = authorId;
    }

    public Book_23110236 getBook() {
        return book;
    }

    public void setBook(Book_23110236 book) {
        this.book = book;
    }

    public Author_23110236 getAuthor() {
        return author;
    }

    public void setAuthor(Author_23110236 author) {
        this.author = author;
    }
}