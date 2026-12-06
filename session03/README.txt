LIBRARYHIBERNATE - SESSION 2 + SESSION 3
ECLIPSE NORMAL JAVA PROJECT (NOT MAVEN)
=======================================

HIBERNATE VERSION
-----------------
The source code uses Hibernate 5.x and javax.persistence imports.
Use a matching Hibernate 5.x setup (for example Hibernate 5.6.x).
If your class uses Hibernate 6, the imports/configuration need to be changed
to jakarta.persistence and the matching Hibernate 6 dialect.

1. DATABASE
-----------
Run in MySQL:

CREATE DATABASE IF NOT EXISTS library_db;

2. MYSQL PASSWORD
-----------------
Open src/hibernate.cfg.xml and replace YOUR_MYSQL_PASSWORD with your actual
MySQL password. Change username if required.

3. ADD JAR FILES IN ECLIPSE
---------------------------
Right-click project -> Build Path -> Configure Build Path -> Libraries ->
Add External JARs.

Add the Hibernate 5.x library JARs, all required dependency JARs, and the
MySQL Connector/J JAR. Click Apply and Close.

4. IMPORT INTO ECLIPSE
----------------------
Extract LibraryHibernate.zip.
In Eclipse: File -> Import -> Existing Projects into Workspace.
Select the extracted LibraryHibernate folder and click Finish.

5. RUN ORDER
------------
First run CheckSetup.java.

For Session 2 sample data, if your tables do not already contain these rows:
1. Run AddMembers.java ONCE (creates members with generated IDs 1, 2, ...).
2. Run LibrarySeeder.java ONCE (creates books with generated IDs).

Session 3 tasks:
3. Run CardDemo.java ONCE. It creates a new member and a library card.
   It persists only Member; CascadeType.ALL saves LibraryCard automatically.
4. Run LoanDemo.java ONCE. It uses existing Member ID 1 and the first three
   existing books. It creates 3 loans, each with daysKept=5 and returned=false.
5. Run WishlistDemo.java ONCE. It uses Member IDs 1 and 2; first member gets
   3 books and second member gets 2 books. This creates 5 join-table rows.
6. Run LoanReport.java. Default member ID is 1.
   To test another member, open Run Configurations -> Arguments and enter
   the member ID, for example 6.

6. MYSQL CHECK QUERIES
----------------------
USE library_db;

DESCRIBE library_cards;
SELECT * FROM library_cards;

DESCRIBE members;
SELECT * FROM members;

DESCRIBE loans;
SELECT * FROM loans;

SELECT * FROM member_wishlist;
SELECT COUNT(*) FROM member_wishlist;

SELECT m.full_name, COUNT(l.loan_id) AS total_loans
FROM members m
LEFT JOIN loans l ON m.member_id = l.member_id
GROUP BY m.member_id, m.full_name;

7. IMPORTANT NOTES
------------------
- Run AddMembers and LibrarySeeder only once if you want the original sample
  records and IDs to stay predictable.
- CardDemo uses card number LC-001. Run it once. If you run it again, change
  the card number to a new unique value, such as LC-002.
- LoanDemo and WishlistDemo are also intended to be run once for the expected
  sample data. Running them again adds more loans; wishlist Set associations
  do not add duplicate member-book pairs.
- LoanReport reads the lazy loans collection and each loan's lazy Book while
  the Session is open. Do not move those reads after session.close().
- The Loan entity owns the foreign keys member_id and book_id.
- Member's loans collection uses mappedBy="member".
- Member's wishlist owns the many-to-many join table member_wishlist.
- FetchType.LAZY is kept on the one-to-one card, one-to-many loans, and
  many-to-one Loan associations as requested.
- If you already have a database from Session 2, keep it. hbm2ddl.auto=update
  adds/updates the new tables and columns; it does not clear your records.
