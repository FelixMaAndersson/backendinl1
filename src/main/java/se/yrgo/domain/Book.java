package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.*;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String title;
    private String genre;
    private int publicationYear;

    @ManyToMany(mappedBy = "books")
    private List<Reader> readers = new ArrayList<>();

    public Book() {
    }

    public Book(String title, String genre, int publicationYear) {
        this.title = title;
        this.genre = genre;
        this.publicationYear = publicationYear;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public List<Reader> getReaders() {
        return readers;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString() {
        return "title: " + title + ", genre: " + genre + ", publicationYear: " + publicationYear;
    }
}