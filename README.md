# Mini Grocery Delivery App (Blinkit Style)

A simple grocery delivery Android app built for the OceanX Agency Kotlin Android assignment.

## Preview
![Mini Grocery App Preview](docs/preview.svg)

## Screenshots

### 1. Login Page (Mobile Number)
<img width="576" height="1280" alt="Login page" src="https://github.com/user-attachments/assets/cadf8da7-2535-4947-acfe-22e195d43db1" />


### 2. Login Page (OTP Verification)
<img width="576" height="1280" alt="Login with otp" src="https://github.com/user-attachments/assets/0b80d97f-68a2-44ca-a624-a62d7125000e" />


### 3. Home Page
<img width="576" height="1280" alt="Home Page" src="https://github.com/user-attachments/assets/bbcae703-10f7-469e-90d7-c48f0b68f6d2" />


### 4. Your Cart Page
<img width="576" height="1280" alt="Your_Cart" src="https://github.com/user-attachments/assets/a1f9e64a-aab9-4604-b876-ae0fdb9e6469" />


### 5. Checkout Page
<img width="576" height="1280" alt="Checkout " src="https://github.com/user-attachments/assets/3e10f9cb-0ed1-47b8-b628-3560988afa54" />


### 6. Order Success Page
<img width="576" height="1280" alt="Order Placed" src="https://github.com/user-attachments/assets/7723e81a-76b5-4b1b-9bb0-b03041f8d870" />


## Features
- Login with mobile number and mock OTP verification. Use OTP `1234`.
- Home screen with search, category filtering, product image, product name, price, and add-to-cart controls.
- Cart screen with added items, quantity increase/decrease, explicit remove action, and bill summary.
- Checkout screen with delivery address validation and payment options for COD or online payment.
- Order success screen with order ID, estimated delivery time, total, payment method, item count, address, and success message.

## Tech Stack
- Kotlin only.
- Jetpack Compose UI with Material 3 components.
- MVVM using ViewModel and LiveData.
- Room database for local cart persistence.
- Compose lazy lists and grids for product and cart screens.
- Single-activity Compose screen flow.
- Day/night color resources for dark mode support.
- Coil Compose for remote product images.

## How To Run
1. Open `MiniGroceryApp` in Android Studio.
2. Sync the Gradle files.
3. Run the app on an emulator or Android device with API 24+.
4. Enter any valid 10-digit Indian mobile number.
5. Use OTP `1234` to continue.

## Submission Notes
- Debug APK path: `app/build/outputs/apk/debug/app-debug.apk`
- Project package: `com.example.minigroceryapp`
- Main activity: `MainActivity`
