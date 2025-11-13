package com.bookstore.services;

import com.bookstore.entities.Books;
import com.bookstore.repository.BookRepositiries;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepositiries booksRepository;

    public BookService(BookRepositiries booksRepository) {
        this.booksRepository = booksRepository;
    }

    // Save book and decode Base64 image if provided
    public Books addBook(Books book) {
        if (book.getBookCoverImageBase64() != null && !book.getBookCoverImageBase64().isEmpty()) {
            byte[] imageBytes = Base64.getDecoder().decode(book.getBookCoverImageBase64());
            book.setBookCoverImage(imageBytes);
        }
        return booksRepository.save(book);
    }

    // READ - Get all books
    public List<Books> getAllBooks() {
        return booksRepository.findAll();
    }

    // READ - Get book by ID
    public Optional<Books> getBookById(Long id) {
        return booksRepository.findById(id);
    }

    // UPDATE - Update existing book
    public Books updateBook(Long id, Books updatedBook) {
        return booksRepository.findById(id).map(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            book.setIsbn(updatedBook.getIsbn());
            book.setPublicationDate(updatedBook.getPublicationDate());
            book.setPrice(updatedBook.getPrice());
            book.setStockQuantity(updatedBook.getStockQuantity());
            book.setBookCoverImage(updatedBook.getBookCoverImage());
            return booksRepository.save(book);
        }).orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    // DELETE - Delete book by ID
    public void deleteBook(Long id) {
        if (!booksRepository.existsById(id)) {
            throw new RuntimeException("Book not found with id: " + id);
        }
        booksRepository.deleteById(id);
    }
}
