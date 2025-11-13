package com.bookstore.controller;

import com.bookstore.entities.Books;
import com.bookstore.services.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService booksService;

    public BookController(BookService booksService) {
        this.booksService = booksService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBook(@RequestBody Books book) {
        try {
            Books savedBook = booksService.addBook(book);
            return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to save book: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // READ - Get all books
    @GetMapping
    public ResponseEntity<List<Books>> getAllBooks() {
        return ResponseEntity.ok(booksService.getAllBooks());
    }

    // READ - Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Books> getBookById(@PathVariable Long id) {
        return booksService.getBookById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE - Update book
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateBook(@PathVariable Long id, @RequestBody Books updatedBook) {
        Map<String, Object> response = new HashMap<>();
        try {
            Books book = booksService.updateBook(id, updatedBook);
            response.put("message", "✅ Book with ID " + id + " updated successfully.");
            response.put("updatedBook", book);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("message", "❌ Book not found with ID " + id);
            return ResponseEntity.status(404).body(response);
        }
    }


    // DELETE - Delete book
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        try {
            booksService.deleteBook(id);
            return ResponseEntity.ok("✅ Book with ID " + id + " deleted successfully.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body("Book not found with ID " + id);
        }
    }

}
