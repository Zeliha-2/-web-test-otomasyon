# Test Plan

**Goal:** check that bookings can be created and read, and that invalid data is rejected.

**In scope:** health check, creating and reading bookings, input validation, deleting without authorization.

**Out of scope:** login, updating bookings, authorized deletion, performance and user interface.

**Techniques:** positive testing, negative testing and equivalence partitioning (valid and invalid groups of input data).

**Tools:** Postman, Newman, SQL (SQLite).

**Assumption:** there is no formal requirement for validation errors. These tests expect status 400 for invalid data, which is common REST practice. In a real project, I would confirm this with the product owner.

**Risks:** the API is public and shared. Other users can change data, and the service can be slow or reset.
