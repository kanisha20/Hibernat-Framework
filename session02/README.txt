LIBRARYHIBERNATE - ECLIPSE (NON-MAVEN) PROJECT
================================================

This project is made for Hibernate 5.x with javax.persistence imports.
It is a normal Java project, NOT a Maven project.

1. DATABASE SETUP
-----------------
Open MySQL and run:

CREATE DATABASE library_db;

2. CONFIGURATION
----------------
Open src/hibernate.cfg.xml.
Change YOUR_MYSQL_PASSWORD to your actual MySQL root password.
If your MySQL username is not root, change that too.

3. ADD JAR FILES IN ECLIPSE
---------------------------
This project does not include Hibernate/MySQL JAR files because their versions
must match the Hibernate setup already used in your class.

In Eclipse:
- Right-click the project -> Build Path -> Configure Build Path.
- Open the Libraries tab.
- Choose Add External JARs.
- Add Hibernate 5.x libraries and all required dependency JARs.
- Add the MySQL Connector/J JAR.
- Click Apply and Close.

Use Hibernate 5.x (for example 5.6.x) with this code. These source files use
javax.persistence.*. If your existing project uses Hibernate 6, it needs
jakarta.persistence imports and a matching Hibernate configuration.

4. IMPORT PROJECT
-----------------
- Extract LibraryHibernate.zip.
- In Eclipse choose File -> Import -> Existing Projects into Workspace.
- Select the extracted LibraryHibernate folder.
- Finish.

5. RUN ORDER
------------
First run CheckSetup.java to check the connection and create/update tables.
Then run:
- AddMembers.java
- BookStates.java
- LibrarySeeder.java (RUN ONLY ONCE)

6. MYSQL CHECKS
---------------
Run these commands in MySQL:

USE library_db;
DESCRIBE books;
DESCRIBE members;
SELECT * FROM members;
SELECT * FROM books;
SELECT COUNT(*) FROM books;

Expected:
- members has 5 inserted rows if AddMembers is run once.
- LibrarySeeder inserts 10 books if run once.
- BookStates inserts one book with book_code BK-STATE and final price 550.00.

IMPORTANT:
- Do not run AddMembers repeatedly if you want exactly 5 members.
- Do not run LibrarySeeder repeatedly. book_code is UNIQUE, so repeating it
  causes a duplicate-key error.
- If you already inserted records earlier, check the tables before running
  these programs again.
- For the BookStates demo, BK-STATE must not already exist in books.

7. NOTE ABOUT THE OLD TABLE
---------------------------
The task says the old table named Book may remain in MySQL. If it exists,
drop it manually before checking the new schema:

DROP TABLE Book;

The new entity table is named books (lowercase).
