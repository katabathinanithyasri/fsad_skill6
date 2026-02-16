package com.klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Book;
import com.klu.repo.BookRepo;

@Service
public class BookService {

    @Autowired
    BookRepo br;

    public String getWelcome() {
        return "Welcome to the Online Library System!";
    }

    public int getBookCount() {
        return (int) br.count();
    }

    public double getSamplePrice() {
        return 499.99;
    }

    public List<Book> getAllBooks() {
        return br.findAll();
    }

    public Book getBookById(Long id) {
        return br.findById(id).orElse(null);
    }

    public String searchBook(String title) {
        return "You searched for book titled: " + title;
    }

    public String getAuthor(String name) {
        return "Books written by Author: " + name;
    }

    public Book addBook(Book book) {
        return br.save(book);
    }

    public void deleteBook(Long id) {
        br.deleteById(id);
    }
}

