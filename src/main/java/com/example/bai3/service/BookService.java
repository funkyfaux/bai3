package com.example.bai3.service;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.bai3.model.Book;

@Service
public class BookService {
    private List<Book> books = new ArrayList<>(List.of(
        new Book(1, "To Kill a Mockingbird", "Harper Lee"),
        new Book(2, "1984", "George Orwell"),
        new Book(3, "The Great Gatsby", "F. Scott Fitzgerald")
    ));
    public List<Book> getAllBooks() {
        return books;
    }
    public Book getBookById(int id) {
        return books.stream().filter(book -> book.getId() == id).findFirst().orElse(null);
    }
    public void addBook(Book book) {
        // If no id provided (0), assign next available id
        if (book.getId() == 0) {
            int nextId = books.stream().mapToInt(Book::getId).max().orElse(0) + 1;
            book.setId(nextId);
        }
        books.add(book);
    }
    public void updateBook(int id, Book updatedBook) {
        Book book = getBookById(id);
        if (book != null) {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
        }
    }
    public void deleteBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }
}