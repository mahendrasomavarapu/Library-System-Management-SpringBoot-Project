# Library Management System (Spring Boot)

Admin login: **admin** / **admin**

Educational library desk: books, authors, publishers, and categories with CSV export. This fork fixes local-run bugs and improves pagination, search, and error handling.

## Run locally

Prerequisites: **Java 17** and **Maven 3.6+**.

```bash
cd Library-System-Management-SpringBoot-Project
mvn spring-boot:run
```

Open [http://localhost:9080](http://localhost:9080) and sign in.

The app uses an **in-memory H2** database (no MySQL). H2 console: [http://localhost:9080/h2-console](http://localhost:9080/h2-console)  
JDBC URL: `jdbc:h2:mem:librarydb` · user `sa` · empty password.

```bash
mvn test
```

## What was fixed (branch `mahendra`)

- H2 reserved table name `user` → `users` (login/startup no longer fails on H2)
- Seed data only if admin is missing; category typo cleaned up
- Missing detail templates (`list-author`, `list-category`, `list-publisher`)
- Publisher update returned a non-existent view (`update-publishers`)
- Book search used `@Param` instead of `@RequestParam`
- Book detail page indexed `Set` as a list (`categories[0]`)
- CSV export NPE when the file name did not match an enum
- Pagination loaded every row into memory
- Tests lived in the wrong package so the Spring context never loaded
- Footer fragment name missing; login layout used Bootstrap 3 offset classes
- Global error page instead of a blank 500 with whitelabel disabled
- Navbar search, H2 console, and a clearer README

## Stack

Spring Boot 2.6.4, Spring MVC, Spring Security, Thymeleaf, JPA/Hibernate, H2, Maven.

Not investment or production-grade library software — a learning sample.
