INSERT INTO books (id, title, author) VALUES (1, 'Clean Code', 'Robert C. Martin');
INSERT INTO books (id, title, author) VALUES (2, 'Effective Java', 'Joshua Bloch');
INSERT INTO books (id, title, author) VALUES (3, 'Hibernate Tips', 'Thorben Janssen');

INSERT INTO members (id, name) VALUES (1, 'Aarav');
INSERT INTO members (id, name) VALUES (2, 'Diya');

INSERT INTO loans (id, member_id, book_id) VALUES (1, 1, 1);
INSERT INTO loans (id, member_id, book_id) VALUES (2, 1, 2);
INSERT INTO loans (id, member_id, book_id) VALUES (3, 2, 3);
