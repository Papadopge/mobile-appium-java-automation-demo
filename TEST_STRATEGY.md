# Mobile Test Strategy

## Objective
Validate the highest-risk customer journeys of a native Android commerce application.

## In scope
- Authentication
- Login validation
- Product selection
- Cart navigation
- Checkout customer information
- Checkout overview

## Automation approach
- Appium + UiAutomator2
- Java 17
- TestNG
- Page Object Model
- Explicit waits
- Accessibility IDs where available
- XPath only where a stable accessibility locator is unavailable

## Key risks
- Authentication failures
- Broken product-to-cart flow
- Navigation regression
- Checkout form defects
- Device/emulator-specific UI timing issues

## Exit criteria
- All critical smoke tests pass
- No blocker defects remain open
- Login, cart and checkout flows complete successfully
