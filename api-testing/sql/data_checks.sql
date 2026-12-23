-- CHECK 1: Bookings where check-out is not after check-in
SELECT id, checkin, checkout FROM bookings WHERE checkout <= checkin;

-- CHECK 2: Bookings with a negative price
SELECT id, total_price FROM bookings WHERE total_price < 0;

-- CHECK 3: Bookings linked to a guest that does not exist
SELECT b.id, b.guest_id FROM bookings b LEFT JOIN guests g ON g.id = b.guest_id WHERE g.id IS NULL;

-- CHECK 4: Email addresses used by more than one guest
SELECT email, COUNT(*) AS guest_count FROM guests GROUP BY email HAVING COUNT(*) > 1;

-- CHECK 5: Overlapping bookings for the same room
SELECT a.id, b.id, a.room FROM bookings a JOIN bookings b
  ON a.room = b.room AND a.id < b.id AND a.checkin < b.checkout AND b.checkin < a.checkout;
