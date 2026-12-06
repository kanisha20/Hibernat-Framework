# LibraryHibernate — Session 5

This is a plain Hibernate (no Spring Boot) Maven project implementing all four tasks from the supplied screenshot.

## Requirements
- JDK 17
- Maven 3.8+
- Internet connection for Maven to download dependencies

## Run in Eclipse
1. Extract the ZIP.
2. In Eclipse choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `LibraryHibernate` folder and finish.
4. Wait for Maven dependencies to download.
5. Run each class as **Java Application**:
   - `com.library.FirstLevelCacheTest`
   - `com.library.SecondLevelCacheTest`
   - `com.library.CachePerformance`
   - `com.library.LoanSummary`

You can also run from the project folder:
```bash
mvn -q compile exec:java -Dexec.mainClass=com.library.FirstLevelCacheTest
mvn -q compile exec:java -Dexec.mainClass=com.library.SecondLevelCacheTest
mvn -q compile exec:java -Dexec.mainClass=com.library.CachePerformance
mvn -q compile exec:java -Dexec.mainClass=com.library.LoanSummary
```

For the two cache tests, pass a different existing Book ID as an optional program argument (default is `1`).

## What each task demonstrates
1. **FirstLevelCacheTest** — same Book loaded twice in one Session returns the same Java object; loading it in a second Session returns a different Java object. Second-level cache is disabled so the SQL log shows two SELECT statements.
2. **SecondLevelCacheTest** — Book uses `@Cacheable` and `@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)`. Two separate Sessions load the same Book; with Ehcache second-level caching enabled, the SQL log should show one SELECT statement.
3. **CachePerformance** — fetches all Book IDs with one HQL query before timing. It performs 50 rounds, opening a new Session for each Book load, and prints elapsed milliseconds plus the second-level cache hit count for cache OFF and ON.
4. **LoanSummary** — one HQL fetch-join query prints each Member and the titles of their Loans, then prints the prepared statement count (expected: `1`).

## Database
For a self-contained demonstration, the project uses an in-memory H2 database and `import.sql` sample records. The database is created automatically when each program starts. To connect your own database, edit the JDBC driver, URL, username, password, dialect, and schema setting in `src/main/resources/hibernate.cfg.xml`. Ensure your tables/columns match the entity mappings:
- `books(id, title, author)`
- `members(id, name)`
- `loans(id, member_id, book_id)`

The screenshot does not specify your existing entity field names, table names, database credentials, or Hibernate version. If your class setup differs, adapt the mappings/configuration to your existing project before submitting.
