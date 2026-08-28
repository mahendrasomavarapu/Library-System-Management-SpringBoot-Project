# Library System Management (Mahendra fork)

- Upstream (read-only): `origin` → `syedfaru-555/Library-System-Management-SpringBoot-Project` (**push 403**).
- Our remote: `mahendra-origin` → `mahendrasomavarapu/Library-System-Management-SpringBoot-Project`.
- Working branch: **`mahendra`**. Push: `git push mahendra-origin mahendra`.

## Stack

- Spring Boot **2.6.4**, Java **17** (`openjdk@17`), Maven, H2.
- Do not use the Mac default Java 8.
- User JPA table: `users`. Search endpoints take `@RequestParam`.
- Tests live under package `knf.dev`.
- Browser login needs CSRF; raw POST without token fails.

## Guards

- Never force-push or push `mahendra` to `origin`.
- Keep the sample runnable locally (`mvn spring-boot:run`). Do not turn it into a Namecheap PHP app.
