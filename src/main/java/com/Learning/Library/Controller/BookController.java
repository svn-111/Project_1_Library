package com.Learning.Library.Controller;

import com.Learning.Library.model.Book;
import com.Learning.Library.repository.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository bookRepository;

    public BookController(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    @GetMapping
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    @PostMapping
    public Book createBooks(@RequestBody Book book){
        return bookRepository.save(book);
    }

    @GetMapping("/{id}")
    public Book findBookById(@PathVariable long id){
        return bookRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id")
    public Book updateStudent(@PathVariable long id, @RequestBody Book bookdetails){
        Book book = bookRepository.findById(id).orElse(null);

        if(book != null){
            book.setTitle(bookdetails.getTitle());
            book.setAuthor(bookdetails.getAuthor());

            return bookRepository.save(book);
        }
        else
            return null;
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable long id){
        if(bookRepository.existsById(id)){
            bookRepository.deleteById(id);
            return "Book Deleted";
        }
        else
            return "Book Not Found";
    }

}
