# Mobile App Test Automation — Appium + Java

A native Android automation portfolio project using Appium, Java, TestNG and the Page Object Model.

## Demo application

This project targets Sauce Labs' **Swag Labs sample mobile application** (`2.7.1`), which Sauce Labs published as a native sample app for Android/iOS automation learning.

Download the Android APK from the Sauce Labs sample-app-mobile `2.7.1` release and place it here:

```text
apps/Android.SauceLabs.Mobile.Sample.app.2.7.1.apk
```

Source/release project:
https://github.com/saucelabs/sample-app-mobile/releases/tag/2.7.1

> The Sauce Labs repository is archived, but remains useful as a public native-app automation demo target.

## What this project demonstrates

- Native Android UI automation
- Appium + UiAutomator2
- Java + TestNG
- Page Object Model
- Explicit waits
- Accessibility ID locators
- Positive and negative login scenarios
- Product/cart flow
- Checkout workflow
- Reusable driver setup

## Automated scenarios

1. Valid login
2. Empty-credentials validation
3. Add product to cart
4. Reach checkout overview

## Project structure

```text
mobile-appium-java-demo/
├── apps/
├── src/test/java/
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   ├── ProductsPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   ├── tests/
│   │   ├── BaseTest.java
│   │   ├── LoginTests.java
│   │   └── ShoppingFlowTests.java
│   └── utils/
│       └── DriverFactory.java
├── TEST_STRATEGY.md
├── pom.xml
└── testng.xml
```

## Prerequisites

- Java 17+
- Maven
- Node.js
- Appium 2
- UiAutomator2 driver
- Android SDK
- Android Emulator

Install Appium:

```bash
npm install -g appium
```

Install UiAutomator2:

```bash
appium driver install uiautomator2
```

Verify Appium:

```bash
appium driver list --installed
```

## Run

Start an Android emulator.

Then start Appium in one terminal:

```bash
appium
```

In another terminal:

```bash
mvn clean test
```

To override defaults:

```bash
mvn clean test -DdeviceName="Pixel_7_API_35" -DappiumUrl="http://127.0.0.1:4723"
```

## Demo credentials

```text
Username: standard_user
Password: secret_sauce
```

## Portfolio description

**Mobile App Test Automation**

Designed a native Android automation framework using Appium, Java and TestNG, applying the Page Object Model and explicit waits. Coverage includes positive and negative authentication, product/cart flows and checkout validation.

**Tech:** Appium · Java · TestNG · UiAutomator2 · Android · Maven
