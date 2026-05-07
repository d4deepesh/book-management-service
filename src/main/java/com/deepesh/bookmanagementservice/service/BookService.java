package com.deepesh.bookmanagementservice.service;

import com.deepesh.bookmanagementservice.dto.BookRequest;
import com.deepesh.bookmanagementservice.dto.BookResponse;
import com.deepesh.bookmanagementservice.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    Page<BookResponse> getAll(Pageable pageable);

    BookResponse getById(Long id);

    BookResponse create(BookRequest request);

    BookResponse update(Long id, BookRequest request);

    void delete(Long id);

}
