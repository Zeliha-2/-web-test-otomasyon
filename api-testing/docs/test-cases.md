# Test Cases

Test run: 23 December 2026

| ID | Test case | Type | Expected | Actual | Result |
|---|---|---|---|---|---|
| TC-01 | Health check | Positive | 201 | 201 | Pass |
| TC-02 | Create booking with valid data | Positive | 200, data saved correctly | As expected | Pass |
| TC-03 | Get the created booking | Positive | 200, correct last name | As expected | Pass |
| TC-04 | Get a booking that does not exist | Negative | 404 | 404 | Pass |
| TC-05 | Delete a booking without authorization | Negative | 403 | 403 | Pass |
| TC-06 | Create booking without first name | Negative | 400 | 500 | Fail (BUG-01) |
| TC-07 | Check-out before check-in | Negative | 400 | 200 | Fail (BUG-02) |
| TC-08 | Negative price | Negative | 400 | 200 | Fail (BUG-03) |
| TC-09 | Text as price | Negative | 400 | 200, price saved as `null` | Fail (BUG-04) |
| TC-10 | Invalid check-in date | Negative | 400 | 200, date saved as `0NaN-aN-aN` | Fail (BUG-05) |
