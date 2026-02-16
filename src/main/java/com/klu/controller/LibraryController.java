package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Book;
import com.klu.service.BookService;

@RestController
@CrossOrigin
@RequestMapping("/api/books")
public class LibraryController {

    @Autowired
    BookService bs;

    // Welcome
    @GetMapping("/welcome")
    public String welcome() {
        return bs.getWelcome();
    }

    // Count
    @GetMapping("/count")
    public int getCount() {
        return bs.getBookCount();
    }

    // Price
    @GetMapping("/price")
    public double getPrice() {
        return bs.getSamplePrice();
    }

    // Get All Books
    @GetMapping
    public List<Book> getAllBooks() {
        return bs.getAllBooks();
    }

    // Get Book By ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bs.getBookById(id);
    }

    // Search
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return bs.searchBook(title);
    }

    // Author
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return bs.getAuthor(name);
    }

    // Add Book
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bs.addBook(book);
    }

    // Delete Book
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bs.deleteBook(id);
        return "Book deleted successfully";
    }
}
