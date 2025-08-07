package org.example.mini_project.controllers;

import org.example.mini_project.entities.Author;
import org.example.mini_project.services.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("author")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<Author> getAll(){
        return authorService.getAll();
    }

    @GetMapping("/{id}")
    public Author getById(@PathVariable Long id){
        return authorService.getAuthorById(id);
    }

    @PostMapping
    public Author addAuthor(@RequestBody Author author){
        Author addedAuthor = authorService.addAuthor(author);
        return addedAuthor;
    }

    @PutMapping("/{id}")
    public Author getById(@PathVariable Long id, @RequestBody Author author){
        Author updatedAuthor = authorService.updateAuthor(id, author);
        return updatedAuthor;
    }

    @DeleteMapping("/{id}")
    public void deleteAuthor(@PathVariable Long id){
        authorService.deleteAuthor(id);
    }
}
