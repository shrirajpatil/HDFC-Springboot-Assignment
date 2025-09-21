package org.example.controller;


import org.example.model.Book;
import org.example.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    // POST /books
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    // GET /books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // GET /books/{id}
    @GetMapping("/{id}")
    public Optional<Book> getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    // PUT /books/{id}
    @PutMapping("/{id}")
    public Optional<Book> updateBook(@PathVariable int id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    // DELETE /books/{id}
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        boolean deleted = bookService.deleteBook(id);
        return deleted ? "Book deleted" : "Book not found";
    }

    // GET /books/search?author=xyz
    @GetMapping("/search")
    public List<Book> getBooksByAuthor(@RequestParam String author) {
        return bookService.getBooksByAuthor(author);
    }

    // GET /books/filter?price=500
    @GetMapping("/filter")
    public List<Book> getBooksCheaperThan(@RequestParam double price) {
        return bookService.getBooksCheaperThan(price);
    }

    // BONUS: GET /books/count
    @GetMapping("/count")
    public int getTotalBooks() {
        return bookService.getTotalBooks();
    }

    // BONUS: GET /books/most-expensive
    @GetMapping("/most-expensive")
    public Optional<Book> getMostExpensiveBook() {
        return bookService.getMostExpensiveBook();
    }
}
