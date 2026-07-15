# Test Cases for SauceDemo Web Application

Here are the manual test cases designed for the SauceDemo web application. These test cases cover the core functionalities including Login, Cart management, and Checkout processes.

---

## 1. Login Module Test Cases

| Test Case ID | Test Scenario | Steps to Execute | Test Data | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC_LOGIN_01** | Valid Login | 1. Navigate to the URL<br>2. Enter Username<br>3. Enter Password<br>4. Click Login | Username: `standard_user`<br>Password: `secret_sauce` | User should be successfully redirected to the 'Products' page. | ✅ Pass |
| **TC_LOGIN_02** | Attempt to login with a locked-out account | 1. Navigate to the URL<br>2. Enter Username<br>3. Enter Password<br>4. Click Login | Username: `locked_out_user`<br>Password: `secret_sauce` | Error message "Epic sadface: Sorry, this user has been locked out." should be displayed. | ✅ Pass |
| **TC_LOGIN_03** | Attempt to login with an invalid password | 1. Navigate to the URL<br>2. Enter a valid Username<br>3. Enter an invalid Password<br>4. Click Login | Username: `standard_user`<br>Password: `wrong_123` | Error message "Epic sadface: Username and password do not match any user in this service" should be displayed. | ✅ Pass |
| **TC_LOGIN_04** | Attempt to login with empty fields | 1. Navigate to the URL<br>2. Leave Username and Password fields empty<br>3. Click Login | Username: `[Blank]`<br>Password: `[Blank]` | Error message "Epic sadface: Username is required" should be displayed. | ✅ Pass |

---

## 2. Cart Module Test Cases

| Test Case ID | Test Scenario | Steps to Execute | Test Data | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC_CART_01** | Add a single product to the cart | 1. Login to the system<br>2. Click 'Add to cart' on any product | Logged in as: `standard_user`<br>Product: Sauce Labs Backpack | The cart badge at the top right should update to '1'. Button changes to 'Remove'. | ✅ Pass |
| **TC_CART_02** | Add multiple products to the cart | 1. Login to the system<br>2. Click 'Add to cart' on two different products | Logged in as: `standard_user` | The cart badge should update to '2'. Both buttons should change to 'Remove'. | ✅ Pass |
| **TC_CART_03** | Remove a product from the main products page | 1. Add a product to the cart<br>2. Click the 'Remove' button on the same product | Logged in as: `standard_user` | The cart badge should disappear (or decrease). Button reverts to 'Add to cart'. | ✅ Pass |
| **TC_CART_04** | Remove a product from inside the Cart page | 1. Add a product<br>2. Click the Cart icon<br>3. Click 'Remove' next to the item | Logged in as: `standard_user` | The product should be removed from the cart list. The cart badge should update. | ✅ Pass |
| **TC_CART_05** | Verify cart retains items after a page refresh | 1. Add a product to the cart<br>2. Refresh the web browser page | Logged in as: `standard_user` | The cart badge should still show '1'. The item must remain in the cart. | ✅ Pass |

---

## 3. Checkout Module Test Cases

| Test Case ID | Test Scenario | Steps to Execute | Test Data | Expected Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC_CHECKOUT_01** | Navigate to the Checkout information page | 1. Go to the Cart page<br>2. Click the 'Checkout' button | Logged in as: `standard_user`<br>With items in cart | User should be redirected to the 'Checkout: Your Information' page. | ✅ Pass |
| **TC_CHECKOUT_02** | Attempt to continue with an empty First Name | 1. Leave First Name empty<br>2. Enter Last Name and Zip<br>3. Click 'Continue' | First Name: `[Blank]`<br>Last Name: `Doe`<br>Zip: `12345` | Error message "Error: First Name is required" should be displayed. | ✅ Pass |
| **TC_CHECKOUT_03** | Attempt to continue with an empty Last Name | 1. Enter First Name<br>2. Leave Last Name empty<br>3. Enter Zip<br>4. Click 'Continue' | First Name: `John`<br>Last Name: `[Blank]`<br>Zip: `12345` | Error message "Error: Last Name is required" should be displayed. | ✅ Pass |
| **TC_CHECKOUT_04** | Attempt to continue with an empty Zip/Postal Code | 1. Enter First Name and Last Name<br>2. Leave Zip Code empty<br>3. Click 'Continue' | First Name: `John`<br>Last Name: `Doe`<br>Zip: `[Blank]` | Error message "Error: Postal Code is required" should be displayed. | ✅ Pass |
| **TC_CHECKOUT_05** | Successful submission of checkout information | 1. Enter valid First Name, Last Name, and Zip<br>2. Click 'Continue' | First Name: `John`<br>Last Name: `Doe`<br>Zip: `12345` | Valid checkout overview should be displayed. | ✅ Pass |
| **TC_CHECKOUT_06** | Successfully complete the purchase (Finish Order) | 1. From the Overview page, review the items and total<br>2. Click 'Finish' | Items reviewed and total verified | "Thank you for your order!" message and a green checkmark should be displayed. | ✅ Pass |
| **TC_CHECKOUT_07** | Verify the Cancel button functionality | 1. Go to the Checkout info page<br>2. Click the 'Cancel' button | N/A | User should be redirected back to the Cart page. | ✅ Pass |