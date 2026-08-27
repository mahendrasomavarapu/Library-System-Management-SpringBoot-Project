package com.knf.dev.librarymanagementsystem;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.knf.dev.librarymanagementsystem.entity.Author;
import com.knf.dev.librarymanagementsystem.entity.Book;
import com.knf.dev.librarymanagementsystem.entity.Category;
import com.knf.dev.librarymanagementsystem.entity.Publisher;
import com.knf.dev.librarymanagementsystem.entity.Role;
import com.knf.dev.librarymanagementsystem.entity.User;
import com.knf.dev.librarymanagementsystem.repository.UserRepository;
import com.knf.dev.librarymanagementsystem.service.BookService;

@SpringBootApplication
public class Application {

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private BookService bookService;

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	public CommandLineRunner initialCreate() {
		return (args) -> {
			if (userRepository.findByEmail("admin") != null) {
				return;
			}

			var book = new Book("AP1287", "Spring in Action", "CXEF12389", "Book description");
			book.addAuthors(new Author("Matt", "Dummy description"));
			book.addCategories(new Category("Software"));
			book.addPublishers(new Publisher("Manning"));
			bookService.createBook(book);

			var book1 = new Book("BP567R", "Spring Microservices", "KCXEF12389", "Description1");
			book1.addAuthors(new Author("Maxwell", "Test description1"));
			book1.addCategories(new Category("Cloud"));
			book1.addPublishers(new Publisher("Packt"));
			bookService.createBook(book1);

			var book2 = new Book("GH67F", "Spring Boot", "UVJH", "description2");
			book2.addAuthors(new Author("Josh Lang", "Test description2"));
			book2.addCategories(new Category("Spring"));
			book2.addPublishers(new Publisher("O'Reilly"));
			bookService.createBook(book2);

			var user = new User("admin", "admin", "admin", passwordEncoder.encode("admin"),
					Arrays.asList(new Role("ROLE_ADMIN")));
			userRepository.save(user);
		};
	}
}
