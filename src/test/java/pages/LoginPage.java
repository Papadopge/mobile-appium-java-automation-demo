package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By username = AppiumBy.accessibilityId("test-Username");
    private final By password = AppiumBy.accessibilityId("test-Password");
    private final By loginButton = AppiumBy.accessibilityId("test-LOGIN");
    private final By errorMessage = AppiumBy.accessibilityId("test-Error message");

    public LoginPage(AndroidDriver driver) {
        super(driver);
    }

    public LoginPage enterUsername(String value) {
        type(username, value);
        return this;
    }

    public LoginPage enterPassword(String value) {
        type(password, value);
        return this;
    }

    public ProductsPage loginValidUser(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        tap(loginButton);
        return new ProductsPage(driver);
    }

    public LoginPage loginInvalidUser(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        tap(loginButton);
        return this;
    }

    public String getErrorMessage() {
        return text(errorMessage);
    }
}
