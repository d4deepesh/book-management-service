package com.deepesh.bookmanagementservice.repository;

import com.deepesh.bookmanagementservice.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}


/*
Spring Data JPA auto-generates all CRUD methods at runtime.

When you write:

public interface BookRepository extends JpaRepository<Book, Long> {}


Spring gives you for free:

findAll()
findById()
save()
deleteById()
count()
existsById()
paging & sorting support


No extra class required 🎉
 */