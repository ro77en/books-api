package com.hydrochloride.books_api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    @Column(name = "isbn_13")
    private String isbn13;

    @Column(name = "isbn_10")
    private String isbn10;

    @Column(name = "pub_year")
    private Integer pubYear;

    @Column(name = "pages_number")
    private Integer pagesNumber;

    @Column(name = "book_language")
    private String bookLanguage;

    private String publisher;

    private Double rating;

    private Integer evaluation;

    private Integer reviews;

    private Integer abandoned;

    private Integer rereading;

    @Column(name = "plan_to_read")
    private Integer planToRead;

    private Integer reading;

    @Column(name = "already_read")
    private Integer alreadyRead;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String genre;

    private Integer male;

    private Integer female;

}