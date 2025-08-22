package com.gjstr.library.controller;

import com.gjstr.library.model.Book;
import com.gjstr.library.service.LibraryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final LibraryService libraryService;

    public BookController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    // добавить книгу
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return libraryService.addBook(book);
    }

    // получить все книги
    @GetMapping
    public List<Book> getAllBooks() {
        return libraryService.getAllBooks();
    }

    // получить книгу по id
    @GetMapping("/{id}")
    public Book getBook(@PathVariable int id) {
        return libraryService.getBookById(id);
    }

    // удалить книгу
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable int id) {
        libraryService.deleteBook(id);
    }
}
