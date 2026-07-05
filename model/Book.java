package com.library.model;

import com.library.enums.Genre;
import com.library.enums.Status;
import jakarta.persistence.*;

@Entity
@Table(name="books")
public class Book {
                    @Id
                    @GeneratedValue(strategy = GenerationType.AUTO)
                    long id;
                    @Column(nullable = false)
                    String title;

                    @Enumerated(EnumType.STRING)
                    Genre genre;
                    @Enumerated(EnumType.STRING)
                    Status status;
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    @ManyToOne
    @JoinColumn(name = "borrowed_by", nullable = true)
    private Member borrowedBy;
                    @Column(nullable = false)
                    int publishedYear;


    public Genre getGenre(Genre genre) {
        return this.genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Member getBorrowedBy() {
        return borrowedBy;
    }

    public void setBorrowedBy(Member borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public Book() {
    }

    public Book(long id, String title, Genre genre, Status status, Author author, Member borrowedBy, int publishedYear) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.status = status;
        this.author = author;
        this.borrowedBy = borrowedBy;
        this.publishedYear = publishedYear;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", genre=" + genre +
                ", status=" + status +
                ", author=" + author +
                ", borrowedBy=" + borrowedBy +
                ", publishedYear=" + publishedYear +
                '}';
    }
}


