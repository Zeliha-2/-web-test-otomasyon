# Bug Report: Success message for quantity 0

**Environment:** https://ecommerce-playground.lambdatest.io, tested on 23 December 2026

**Severity:** Medium

**Steps to reproduce**
1. Open the iMac product page.
2. Change the quantity to `0`.
3. Click **Add to Cart**.
4. Open the shopping cart.

**Expected:** an error message asks for a quantity of 1 or more

**Actual:** the shop shows "Success: You have added iMac to your shopping cart!", but the cart is empty

**Also happens with:** quantity `-1`

**Impact:** customers may think that the product is in their cart
