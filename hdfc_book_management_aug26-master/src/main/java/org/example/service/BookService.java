package org.example.service;

import org.example.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {
    private static List<Book> books = new ArrayList<>();
    private static int currentId = 1;

    // Create
    public Book addBook(Book book) {
        book.setId(currentId++);
        books.add(book);
        return book;
    }

    // Read all
    public List<Book> getAllBooks() {
        return books;
    }

    // Read by ID
    public Optional<Book> getBookById(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst();
    }

    // Update
    public Optional<Book> updateBook(int id, Book updatedBook) {
        Optional<Book> existingBook = getBookById(id);
        existingBook.ifPresent(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setPrice(updatedBook.getPrice());
        });
        return existingBook;
    }

    // Delete
    public boolean deleteBook(int id) {
        return books.removeIf(b -> b.getId() == id);
    }

    // Search by author
    public List<Book> getBooksByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    // Filter by price
    public List<Book> getBooksCheaperThan(double price) {
        return books.stream()
                .filter(b -> b.getPrice() < price)
                .collect(Collectors.toList());
    }

    // Bonus: Total count
    public int getTotalBooks() {
        return books.size();
    }

    // Bonus: Most expensive book
    public Optional<Book> getMostExpensiveBook() {
        return books.stream().max(Comparator.comparing(Book::getPrice));
    }
}
