package com.kluniversity.skill6;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class LibraryController {

    private List<Book> books = new ArrayList<>(Arrays.asList(
        new Book(1, "Clean Code", "Robert Martin"),
        new Book(2, "Spring in Action", "Craig Walls"),
        new Book(3, "Java Programming", "Herbert Schildt")
    ));

    // 1. Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    // 2. Total books count
    @GetMapping("/count")
    public int count() {
        return books.size();
    }

    // 3. Sample book price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4. List of book titles
    @GetMapping("/books")
    public List<String> getBookTitles() {
        List<String> titles = new ArrayList<>();
        for (Book b : books) titles.add(b.getTitle());
        return titles;
    }

    // 5. Book by ID
    @GetMapping("/books/{id}")
    public ResponseEntity<?> getBookById(@PathVariable int id) {
        for (Book b : books) {
            if (b.getId() == id) return ResponseEntity.ok(b);
        }
        return ResponseEntity.status(404).body("Book not found with id: " + id);
    }

    // 6. Search by title
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book with title: " + title;
    }

    // 7. Author by name
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books by author: " + name;
    }

    // 8. Add a book
    @PostMapping("/addbook")
    public ResponseEntity<String> addBook(@RequestBody Book book) {
        books.add(book);
        return ResponseEntity.ok("Book added successfully: " + book.getTitle());
    }

    // 9. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }
}