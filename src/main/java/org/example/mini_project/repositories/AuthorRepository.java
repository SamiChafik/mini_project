package org.example.mini_project.repositories;

import org.example.mini_project.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Query(value = "select * from author where id = :id", nativeQuery = true)
    Author findAuthorById(Long id);
}
