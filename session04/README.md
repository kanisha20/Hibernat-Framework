# LibraryHibernate - Session 4

This is a Maven Java project implementing the four requested Hibernate tasks:
1. CRUD operations in `BookCrud`, each method using its own Session and Transaction.
2. HQL category query with the named parameter `:cat`.
3. HQL pagination with 4 books per page (`setFirstResult` / `setMaxResults`).
4. JPA CriteriaBuilder search for Fiction books within a price range.

## Requirements
- JDK 17 or later
- Maven 3.8 or later
- Internet on the first Maven run so dependencies can be downloaded

The project uses Hibernate 6.6 and an embedded H2 database. The database file is created in the project directory as `librarydb`.

## Run from the project folder

CRUD demo:
```bash
mvn compile exec:java -Dexec.mainClass="com.library.BookCrudDemo"
```

Category HQL query:
```bash
mvn compile exec:java -Dexec.mainClass="com.library.BookQueries"
```

Pagination:
```bash
mvn compile exec:java -Dexec.mainClass="com.library.BookPager"
```

Criteria API search:
```bash
mvn compile exec:java -Dexec.mainClass="com.library.BookSearch"
```

## Add sample books for testing
The screenshot's query and search tasks expect some books to already exist. Run the following SQL in an H2 console, or add rows using a small Hibernate seed program:
```sql
INSERT INTO books (title, category, price) VALUES
('Fiction One', 'Fiction', 300.00),
('Fiction Two', 'Fiction', 450.00),
('Science One', 'Science', 550.00),
('Fiction Three', 'Fiction', 200.00),
('Science Two', 'Science', 700.00),
('Fiction Four', 'Fiction', 500.00);
```
For repeatable tests, use a fresh database or avoid inserting the sample rows more than once.

Each Java program is a separate run because it closes the shared SessionFactory at the end.
