package com.library;

import com.library.service.BookService;
import com.library.repository.BookRepository;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("EXERCISE 1 & EXERCISE 4: Basic Spring Application");
        System.out.println("==================================================");
        BookRepository repo = new BookRepository();
        BookService service = new BookService();
        service.setBookRepository(repo);

        System.out.println("==================================================");
        System.out.println("EXERCISE 2: Implementing Dependency Injection");
        System.out.println("==================================================");
        service.serveBooks();
        System.out.println("Spring Core and Maven Configuration Completed Successfully!");
    }
}
