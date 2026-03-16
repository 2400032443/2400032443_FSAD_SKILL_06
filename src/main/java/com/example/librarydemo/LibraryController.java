package com.example.librarydemo;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.*;
@RestController
public class LibraryController {
    List<Book> books = new ArrayList<>();
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library";
    }
    @GetMapping("/count")
    public int countBooks() {
        return 100;
    }
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }
    @GetMapping("/books")
    public List<String> getBooks() {
        List<String> list = new ArrayList<>();
        list.add("Java Programming");
        list.add("Spring Boot Guide");
        list.add("Data Structures");
        return list;
    }
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book details for ID: " + id;
    }
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by author: " + name;
    }
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book Added Successfully";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }
}