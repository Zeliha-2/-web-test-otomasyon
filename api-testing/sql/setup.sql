-- Sample data. Some rows contain deliberate errors for the checks to find.
CREATE TABLE guests (id INTEGER PRIMARY KEY, full_name TEXT, email TEXT);
CREATE TABLE bookings (id INTEGER PRIMARY KEY, guest_id INTEGER, room INTEGER, checkin TEXT, checkout TEXT, total_price REAL);
INSERT INTO guests VALUES
 (1,'Anna Nowak','anna@example.com'),(2,'Jan Kowalski','jan@example.com'),
 (3,'Eva Smith','eva@example.com'),(4,'Eva Smith','eva@example.com');
INSERT INTO bookings VALUES
 (1,1,101,'2027-01-10','2027-01-15',500),
 (2,2,101,'2027-01-14','2027-01-18',400),
 (3,3,102,'2027-02-10','2027-02-05',300),
 (4,1,103,'2027-03-01','2027-03-03',-50),
 (5,99,104,'2027-03-10','2027-03-12',200);
