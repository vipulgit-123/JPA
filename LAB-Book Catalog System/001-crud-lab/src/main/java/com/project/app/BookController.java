package com.project.app;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return  bookService.createNewBook(book);
    }

    @GetMapping
     public List<Book> getAllBooks() {
        return bookService.getAllBooks();
     }

     @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
     }

     @PutMapping("/{id}")
     public Book updateBookById(@PathVariable Long id, @RequestBody Book book){
        return bookService.updateBook(id,book);
     }

     @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable Long id){
        bookService.deleteBook(id);
     }
}
