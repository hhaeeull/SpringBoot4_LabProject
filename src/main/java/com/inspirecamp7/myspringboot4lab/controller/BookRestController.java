package com.inspirecamp7.myspringboot4lab.controller;

import com.inspirecamp7.myspringboot4lab.controller.dto.BookDTO;
import com.inspirecamp7.myspringboot4lab.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {
    private final BookService bookService;

    // 1. 새 도서 등록
    @PostMapping
    public ResponseEntity<BookDTO.Response> createBook(
            @Valid @RequestBody BookDTO.Request request) {

        BookDTO.Response savedBook = bookService.createBook(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

    // 2. 모든 도서 조회
    @GetMapping
    public ResponseEntity<List<BookDTO.Response>> getAllBooks() {

        List<BookDTO.Response> books = bookService.getAllBooks();

        return ResponseEntity.ok(books);
    }

    // 3. ID로 특정 도서 조회
    // Optional의 map()과 orElse() 사용
    @GetMapping("/{id}")
    public ResponseEntity<BookDTO.Response> getBookById(
            @PathVariable Long id) {

        BookDTO.Response book = bookService.getBookById(id);

        return ResponseEntity.ok(book);
    }

    // 4. ISBN으로 도서 조회
    // BusinessException과 DefaultExceptionAdvice 사용
    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<BookDTO.Response> getBookByIsbn(
            @RequestParam String isbn) {

        BookDTO.Response book = bookService.getBookByIsbn(isbn);

        return ResponseEntity.ok(book);
    }

    // 5. 저자명으로 도서 조회
    @GetMapping("/search/author")
    public ResponseEntity<List<BookDTO.Response>> getBooksByAuthor(
            @RequestParam("author") String author) {

        List<BookDTO.Response> books = bookService.getBooksByAuthor(author);

        return ResponseEntity.ok(books);
    }

    // 6. 도서 정보 수정
    @PutMapping("/{id}")
    public ResponseEntity<BookDTO.Response> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookDTO.Request request) {

        BookDTO.Response updatedBook = bookService.updateBook(id, request);

        return ResponseEntity.ok(updatedBook);
    }

    // 7. 도서 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }
}
