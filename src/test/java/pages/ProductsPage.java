package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    private final By productsTitle =
            By.xpath("//android.widget.TextView[@text='PRODUCTS']");

    private final By firstAddToCart =
            By.xpath("(//*[@content-desc='test-ADD TO CART'])[1]");

    private final By cartButton =
            AppiumBy.accessibilityId("test-Cart");

    public ProductsPage(AndroidDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isVisible(productsTitle);
    }

    public ProductsPage addFirstProductToCart() {
        tap(firstAddToCart);
        return this;
    }

    public CartPage openCart() {
        tap(cartButton);
        return new CartPage(driver);
    }
}
