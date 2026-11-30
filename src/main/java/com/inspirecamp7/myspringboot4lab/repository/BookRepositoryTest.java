package com.inspirecamp7.myspringboot4lab.repository;

import com.inspirecamp7.myspringboot4lab.entity.Book;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    // 도서 등록 테스트

    // 도서 등록 테스트
    @Test
    void testCreateBook() {

        // 첫 번째 도서
        Book book1 = new Book();

        book1.setTitle("스프링 부트 입문");
        book1.setAuthor("홍길동");
        book1.setIsbn("9788956746425");
        book1.setPrice(30000);
        book1.setPublishDate(LocalDate.of(2025, 5, 7));

        // 두 번째 도서
        Book book2 = new Book();

        book2.setTitle("JPA 프로그래밍");
        book2.setAuthor("박둘리");
        book2.setIsbn("9788956746432");
        book2.setPrice(35000);
        book2.setPublishDate(LocalDate.of(2025, 4, 30));

        // 도서 등록
        Book savedBook1 = bookRepository.save(book1);
        Book savedBook2 = bookRepository.save(book2);

        // 첫 번째 도서 확인
        assertThat(savedBook1.getId()).isNotNull();
        assertThat(savedBook1.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(savedBook1.getAuthor()).isEqualTo("홍길동");

        // 두 번째 도서 확인
        assertThat(savedBook2.getId()).isNotNull();
        assertThat(savedBook2.getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(savedBook2.getAuthor()).isEqualTo("박둘리");

        // 등록된 도서 개수 확인
        assertThat(bookRepository.count()).isEqualTo(2);

        System.out.println("도서 2권 등록 성공!");
        System.out.println(savedBook1);
        System.out.println(savedBook2);
    }

    // ISBN으로 도서 조회 테스트
    @Test
    void testFindByIsbn() {

        Book book = new Book();

        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(
                LocalDate.of(2025, 5, 7));

        bookRepository.save(book);

        Optional<Book> result =
                bookRepository.findByIsbn(
                        "9788956746425");

        assertThat(result).isPresent();

        assertThat(result.get().getTitle())
                .isEqualTo("스프링 부트 입문");

        System.out.println("ISBN 조회 성공!");
    }

    // 저자명으로 도서 목록 조회 테스트
    @Test
    void testFindByAuthor() {

        Book book1 = new Book();

        book1.setTitle("스프링 부트 입문");
        book1.setAuthor("홍길동");
        book1.setIsbn("9788956746425");
        book1.setPrice(30000);
        book1.setPublishDate(
                LocalDate.of(2025, 5, 7));

        Book book2 = new Book();

        book2.setTitle("JPA 프로그래밍");
        book2.setAuthor("홍길동");
        book2.setIsbn("9788956746432");
        book2.setPrice(35000);
        book2.setPublishDate(
                LocalDate.of(2025, 4, 30));

        bookRepository.save(book1);
        bookRepository.save(book2);

        List<Book> books =
                bookRepository.findByAuthor("홍길동");

        assertThat(books).hasSize(2);

        System.out.println("저자명 조회 성공!");
        books.forEach(System.out::println);
    }

    // 도서 정보 수정 테스트
    @Test
    void testUpdateBook() {

        Book book = new Book();

        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(
                LocalDate.of(2025, 5, 7));

        Book savedBook = bookRepository.save(book);

        // 도서 정보 수정
        savedBook.setTitle("스프링 부트 완벽 입문");
        savedBook.setPrice(40000);

        bookRepository.save(savedBook);

        Optional<Book> result =
                bookRepository.findByIsbn(
                        "9788956746425");

        assertThat(result).isPresent();

        assertThat(result.get().getTitle())
                .isEqualTo("스프링 부트 완벽 입문");

        assertThat(result.get().getPrice())
                .isEqualTo(40000);

        System.out.println("도서 수정 성공!");
    }

    // 도서 삭제 테스트
    @Test
    void testDeleteBook() {

        Book book = new Book();

        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(
                LocalDate.of(2025, 5, 7));

        Book savedBook = bookRepository.save(book);

        Long bookId = savedBook.getId();

        // 도서 삭제
        bookRepository.deleteById(bookId);

        // 삭제 여부 확인
        Optional<Book> result =
                bookRepository.findById(bookId);

        assertThat(result).isEmpty();

        System.out.println("도서 삭제 성공!");
    }
}
