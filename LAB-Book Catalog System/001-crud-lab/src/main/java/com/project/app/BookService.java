package com.project.app;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createNewBook(Book book) {
         return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book Not Found with ID :"+id));
    }

    public Book updateBook(Long id, Book newbook) {
        return  bookRepository.findById(id)
                .map(book -> {
                    book.setTitle(newbook.getTitle());
                    book.setAuthor(newbook.getAuthor());
                    book.setYearPublished(newbook.getYearPublished());
                    book.setGenre(newbook.getGenre());
                    return bookRepository.save(book);
                })
                .orElseThrow(()->new RuntimeException("Book Not Found with ID :"+id));
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
