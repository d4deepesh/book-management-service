package com.deepesh.bookmanagementservice.service;

import com.deepesh.bookmanagementservice.dto.BookRequest;
import com.deepesh.bookmanagementservice.dto.BookResponse;
import com.deepesh.bookmanagementservice.exception.ResourceNotFoundException;
import com.deepesh.bookmanagementservice.mapper.BookMapper;
import com.deepesh.bookmanagementservice.model.Book;
import com.deepesh.bookmanagementservice.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository repository;
    private final BookMapper mapper;

    @Override
    public Page<BookResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public BookResponse getById(Long id) {
        Book book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        return mapper.toResponse(book);
    }

    @Override
    public BookResponse create(BookRequest request) {
        Book book = mapper.toEntity(request);
        return mapper.toResponse(repository.save(book));
    }

    @Override
    public BookResponse update(Long id, BookRequest request) {
        Book book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        return mapper.toResponse(repository.save(book));
    }


    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Book not found");
        }
        repository.deleteById(id);
    }
}
