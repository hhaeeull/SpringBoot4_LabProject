package com.inspirecamp7.myspringboot4lab.controller.dto;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

public class BookDTO {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookCreateRequest {
        @NotBlank(message = "도서 제목은 필수 입력 항목입니다.")
        private String title;

        @NotBlank(message = "도서 저자는 필수 입력 항목입니다.")
        private String author;

        @NotBlank(message = "ISBN은 필수 입력 항목입니다.")
        private String isbn;

        @NotNull(message = "도서 가격은 필수 입력 항목입니다.")
        @Positive(message = "도서 가격은 0원보다 커야 합니다.")
        private Integer price;

        @NotNull(message = "도서 출판일은 필수 입력 항목입니다.")
        private LocalDate publishDate;

        public Book toEntity() {
            Book book = new Book();
            book.setTitle(this.title);
            book.setAuthor(this.author);
            book.setIsbn(this.isbn);
            book.setPrice(this.price);
            book.setPublishDate(this.publishDate);

            return book;
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookUpdateRequest {
        private Integer price;
        private String title;
        private String author;
        private LocalDate publishDate;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class BookResponse {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer price;
        private LocalDate publishDate;

        public static BookResponse fromEntity(Book book) {
            BookDTO.BookResponse response = new BookDTO.BookResponse();

            response.setId(book.getId());
            response.setTitle(book.getTitle());
            response.setAuthor(book.getAuthor());
            response.setIsbn(book.getIsbn());
            response.setPrice(book.getPrice());
            response.setPublishDate(book.getPublishDate());

            return response;
        }
    }
}