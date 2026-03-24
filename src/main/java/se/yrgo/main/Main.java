package se.yrgo.main;


import jakarta.persistence.*;
import se.yrgo.domain.Author;
import se.yrgo.domain.Book;
import se.yrgo.domain.Reader;

import java.util.List;

/*
 * Since this didn't get that long I left all the assignments in one class.
 * Therefor some variable names ended up a bit weird (e.g. bookyWooks, since books was taken).
 *
 * */

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("databaseConfig");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        // Uppgift 1: Skapa och lagra data

        Author author1 = new Author("George Orwell", "British");
        Author author2 = new Author("Ursula K LeGuin", "American");
        Author author3 = new Author("Ottessa Moshfegh", "American");

        Book book1 = new Book("1984", "Dystopian", 1949);
        Book book2 = new Book("Animal Farm", "Political satire", 1945);
        Book book3 = new Book("The Dispossessed", "Science Fiction", 1974);
        Book book4 = new Book("Homesick For Another World", "Short stories", 2017);
        Book book5 = new Book("Eileen", "Psychological thriller", 2016);

        author1.addBook(book1);
        author1.addBook(book2);
        author2.addBook(book3);
        author3.addBook(book4);
        author3.addBook(book5);

        Reader reader1 = new Reader("Felix", "felix@mail.com");
        Reader reader2 = new Reader("Nahid", "nahid@mail.com");
        Reader reader3 = new Reader("Signe", "signe@mail.com");

        reader1.addBook(book4);
        reader2.addBook(book3);
        reader2.addBook(book5);
        reader3.addBook(book4);

        em.persist(reader1);
        em.persist(reader2);
        em.persist(reader3);
        em.persist(author1);
        em.persist(author2);
        em.persist(author3);


        // Uppgift 2: Hämta alla böcker av en specifik författare (JPQL)

        TypedQuery<Author> query1 = em.createQuery(
                "select a from Author a join a.books b where a.name = :name",
                Author.class
        );

        query1.setParameter("name", "George Orwell");

        Author author = query1.getSingleResult();
        List<Book> books = author.getBooks();

        for (Book book : books) {
            System.out.println(book.getTitle());
        }

        // Uppgift 3: Hämta alla läsare( readers) som har läst en viss bok (member of)

        TypedQuery<Reader> query2 = em.createQuery(
                "select r from Reader r where :book member of r.books",
                Reader.class
        );

        query2.setParameter("book", book4);

        List<Reader> readers = query2.getResultList();

        for (Reader r : readers) {
            System.out.println(r.getName());
        }

        // Uppgift 4: Hämta författare vars böcker har lästs av minst en läsare (join)

        TypedQuery<Author> query3 = em.createQuery(
                "select distinct a from Author a join a.books b join b.readers r",
                Author.class
        );

        List<Author> results = query3.getResultList();
        for (Author t : results) {
            System.out.println(t);
        }

        // Uppgift 5: Räkna antalet böcker per författare (Aggregation Query)

        TypedQuery<Object[]> query4 = em.createQuery(
                "select a.name, count(b) from Author a join a.books b group by a.name",
                Object[].class
        );

        List<Object[]> result = query4.getResultList();

        for (Object[] item : result) {
            System.out.println(item[0] + " has written " + item[1] + " books");
        }

        // Uppgift 6: Named Query - Hämta böcker efter genre (see orm.xml)

        List<Book> bookyWooks = em
                .createNamedQuery("Book.findByGenre", Book.class)
                .setParameter("genre", "Science Fiction")
                .getResultList();

        for (Book b : bookyWooks) {
            System.out.println(b.getTitle());
        }

        tx.commit();
        em.close();
        emf.close();
    }
}