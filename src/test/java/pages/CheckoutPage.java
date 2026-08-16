package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private final By firstName = AppiumBy.accessibilityId("test-First Name");
    private final By lastName = AppiumBy.accessibilityId("test-Last Name");
    private final By postalCode = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private final By continueButton = AppiumBy.accessibilityId("test-CONTINUE");

    private final By overviewTitle =
            By.xpath("//android.widget.TextView[@text='CHECKOUT: OVERVIEW']");

    public CheckoutPage(AndroidDriver driver) {
        super(driver);
    }

    public CheckoutPage fillCustomerInformation(
            String first,
            String last,
            String postal
    ) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, postal);
        return this;
    }

    public CheckoutPage continueCheckout() {
        tap(continueButton);
        return this;
    }

    public boolean isOverviewVisible() {
        return isVisible(overviewTitle);
    }
}
