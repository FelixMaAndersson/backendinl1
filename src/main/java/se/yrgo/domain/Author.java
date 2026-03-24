package se.yrgo.domain;

import jakarta.persistence.*;

import java.util.*;


@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)  //This line is optional
    private int id;
    private String name;
    private String nationality;


    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "AUTHOR_FK")
    private List<Book> books = new ArrayList<>();

    public Author(String name, String nationality) {
        this.name = name;
        this.nationality = nationality;
    }

    public Author(String name) {
        this.name = name;
        this.nationality = null;
    }

    public Author() {

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getNationality() {
        return nationality;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String toString() {
        return "name: " + name + " nationality: " + nationality;
    }

}
