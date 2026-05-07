package com.deepesh.bookmanagementservice.mapper;

import com.deepesh.bookmanagementservice.dto.BookRequest;
import com.deepesh.bookmanagementservice.dto.BookResponse;
import com.deepesh.bookmanagementservice.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    Book toEntity(BookRequest request);

    BookResponse toResponse(Book book);
}