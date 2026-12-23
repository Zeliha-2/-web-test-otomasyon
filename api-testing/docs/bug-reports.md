# Bug Reports

**Environment:** https://restful-booker.herokuapp.com, tested on 23 December 2026

**Valid request body used as the starting point:**

```json
{
  "firstname": "Test",
  "lastname": "Portfolio",
  "totalprice": 120,
  "depositpaid": true,
  "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-15" },
  "additionalneeds": "Breakfast"
}
```

## BUG-01: Server error when first name is missing

**Severity:** Medium | **Test case:** TC-06

**Steps to reproduce**
1. Prepare a `POST /booking` request with the valid body above.
2. Remove the `firstname` field.
3. Send the request.

**Expected:** 400 Bad Request with a clear error message

**Actual:** 500 Internal Server Error

**Impact:** The client does not learn which field is wrong.

## BUG-02: Booking is created with check-out before check-in

**Severity:** High | **Test case:** TC-07

**Steps to reproduce**
1. Prepare a `POST /booking` request with the valid body above.
2. Set `checkin` to `2027-01-15` and `checkout` to `2027-01-10`.
3. Send the request.

**Expected:** 400 Bad Request with a clear error message

**Actual:** 200 OK and the booking is created

**Impact:** Impossible stays can be saved.

## BUG-03: Booking is created with a negative price

**Severity:** High | **Test case:** TC-08

**Steps to reproduce**
1. Prepare a `POST /booking` request with the valid body above.
2. Set `totalprice` to `-50`.
3. Send the request.

**Expected:** 400 Bad Request with a clear error message

**Actual:** 200 OK and the price is saved as `-50`

**Impact:** Payments and reports could be wrong.

## BUG-04: Text price is saved as null

**Severity:** High | **Test case:** TC-09

**Steps to reproduce**
1. Prepare a `POST /booking` request with the valid body above.
2. Set `totalprice` to `"abc"`.
3. Send the request.

**Expected:** 400 Bad Request with a clear error message

**Actual:** 200 OK and the price is saved as `null`

**Impact:** The price is lost and the user sees no error.

## BUG-05: Invalid date is saved as 0NaN-aN-aN

**Severity:** High | **Test case:** TC-10

**Steps to reproduce**
1. Prepare a `POST /booking` request with the valid body above.
2. Set `checkin` to `"not-a-date"`.
3. Send the request.

**Expected:** 400 Bad Request with a clear error message

**Actual:** 200 OK and the date is saved as `0NaN-aN-aN`

**Impact:** The booking has no usable check-in date.
