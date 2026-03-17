package com.klef.fsad.skill6;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome()
    {
        return "Welcome to Online Library System";
    }

    @GetMapping("/count")
    public int count()
    {
        return 100;
    }

    @GetMapping("/price")
    public double price()
    {
        return 499.99;
    }

    @GetMapping("/books")
    public List<String> books()
    {
        List<String> titles = new ArrayList<>();

        titles.add("Spring Boot");
        titles.add("Java Programming");
        titles.add("Microservices");

        return titles;
    }

    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id)
    {
        return "Book Details for ID: " + id;
    }

    @GetMapping("/search")
    public String search(@RequestParam String title)
    {
        return "Searching for book: " + title;
    }

    @GetMapping("/author/{name}")
    public String author(@PathVariable String name)
    {
        return "Books written by: " + name;
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book)
    {
        bookList.add(book);
        return "Book added successfully";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks()
    {
        return bookList;
    }
}