package com.Learning.Library.Controller;

import com.Learning.Library.model.Author;
import com.Learning.Library.repository.AuthorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/author")
public class AuthorController {
    private final AuthorRepository authorRepository;

    public AuthorController(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    @GetMapping
    public List<Author> getAllAuthor(){
        return authorRepository.findAll();
    }

    @PostMapping
    public Author createAuthor(Author author){
        return authorRepository.save(author);
    }
}
