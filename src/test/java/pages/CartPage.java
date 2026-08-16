package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CartPage extends BasePage {

    private final By cartTitle =
            By.xpath("//android.widget.TextView[@text='YOUR CART']");

    private final By checkout =
            AppiumBy.accessibilityId("test-CHECKOUT");

    public CartPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isVisible(cartTitle);
    }

    public CheckoutPage checkout() {
        tap(checkout);
        return new CheckoutPage(driver);
    }
}
