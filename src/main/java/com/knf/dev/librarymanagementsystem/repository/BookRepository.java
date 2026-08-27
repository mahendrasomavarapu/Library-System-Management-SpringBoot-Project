package com.knf.dev.librarymanagementsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.knf.dev.librarymanagementsystem.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

	@Query("SELECT DISTINCT b FROM Book b WHERE lower(b.name) LIKE lower(concat('%', ?1, '%')) "
			+ "OR lower(b.isbn) LIKE lower(concat('%', ?1, '%')) "
			+ "OR lower(b.serialName) LIKE lower(concat('%', ?1, '%'))")
	List<Book> search(String keyword);
}
