package org.example.mini_project.services;

import org.example.mini_project.entities.Author;
import org.example.mini_project.repositories.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepo;

    public AuthorService(AuthorRepository authorRepo) {
        this.authorRepo = authorRepo;
    }

    public List<Author> getAll() {
        return authorRepo.findAll();
    }

    public Author getAuthorById(Long id) {
        return authorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
    }

    public Author addAuthor(Author author) {
        Author savedAuthor = authorRepo.save(author);
        return savedAuthor;
    }

    public Author updateAuthor(Long id, Author author) {
        Author existingAuthor = authorRepo.findAuthorById(id);
        Author updatedAuthor = authorRepo.save(existingAuthor);
        return updatedAuthor;
    }

    public void deleteAuthor(Long id) {
        Author existingAuthor = authorRepo.findAuthorById(id);
        authorRepo.deleteById(id);
    }
}
