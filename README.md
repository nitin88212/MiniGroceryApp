# Mini Grocery Delivery App (Blinkit Style)

A simple grocery delivery Android app built for the OceanX Agency Kotlin Android assignment.

## Preview
![Mini Grocery App Preview](docs/preview.svg)

## Screenshots

### 1. Login Page (Mobile Number)
![Login Mobile Number](screenshots/login_mobile.png)

### 2. Login Page (OTP Verification)
![Login OTP](screenshots/login_otp.png)

### 3. Home Page
![Home Screen](screenshots/home_screen.png)

### 4. Your Cart Page
![Cart Screen](screenshots/cart_screen.png)

### 5. Checkout Page
![Checkout Screen](screenshots/checkout_screen.png)

### 6. Order Success Page
![Order Success](screenshots/order_success.png)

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
