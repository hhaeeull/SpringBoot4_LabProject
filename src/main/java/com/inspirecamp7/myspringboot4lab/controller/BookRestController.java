package com.inspirecamp7.myspringboot4lab.controller;

import com.inspirecamp7.myspringboot4lab.entity.Book;
import com.inspirecamp7.myspringboot4lab.exception.BusinessException;
import com.inspirecamp7.myspringboot4lab.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookRestController {
    @Autowired
    private BookRepository bookRepository;

    // 1. 새 도서 등록
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {

        Book savedBook = bookRepository.save(book);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(savedBook);
    }

    // 2. 모든 도서 조회
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {

        List<Book> books = bookRepository.findAll();

        return ResponseEntity.ok(books);
    }

    // 3. ID로 특정 도서 조회
    // Optional의 map()과 orElse() 사용
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(
            @PathVariable Long id) {

        Optional<Book> result = bookRepository.findById(id);

        return result
                .map(book -> ResponseEntity.ok(book))
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. ISBN으로 도서 조회
    // BusinessException과 DefaultExceptionAdvice 사용
    @GetMapping("/isbn/{isbn}/")
    public Book getBookByIsbn(
            @PathVariable String isbn) {

        return bookRepository.findByIsbn(isbn)
                .orElseThrow(() ->
                        new BusinessException(
                                "ISBN에 해당하는 도서를 찾을 수 없습니다.",
                                HttpStatus.NOT_FOUND
                        )
                );
    }

    // 5. 도서 정보 수정
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody Book book) {

        Optional<Book> result = bookRepository.findById(id);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Book existingBook = result.get();

        existingBook.setTitle(book.getTitle());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setIsbn(book.getIsbn());
        existingBook.setPrice(book.getPrice());
        existingBook.setPublishDate(book.getPublishDate());

        Book updatedBook = bookRepository.save(existingBook);

        return ResponseEntity.ok(updatedBook);
    }

    // 6. 도서 삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        Optional<Book> result = bookRepository.findById(id);

        if (result.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        bookRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
