package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class LoginTests extends BaseTest {

    @Test(description = "Valid user can log in")
    public void validLogin() {
        ProductsPage productsPage =
                loginPage.loginValidUser("standard_user", "secret_sauce");

        Assert.assertTrue(
                productsPage.isLoaded(),
                "Products page should be visible after valid login."
        );
    }

    @Test(description = "Empty credentials display a validation message")
    public void emptyCredentials() {
        loginPage.loginInvalidUser("", "");

        Assert.assertTrue(
                loginPage.getErrorMessage().toLowerCase().contains("username"),
                "Expected a username validation message."
        );
    }
}
