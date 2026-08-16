package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductsPage;

public class ShoppingFlowTests extends BaseTest {

    @Test(description = "User can add a product and open the cart")
    public void addProductToCart() {
        ProductsPage products =
                loginPage.loginValidUser("standard_user", "secret_sauce");

        CartPage cart = products
                .addFirstProductToCart()
                .openCart();

        Assert.assertTrue(
                cart.isLoaded(),
                "Cart page should be visible."
        );
    }

    @Test(description = "User can reach checkout overview")
    public void checkoutFlow() {
        ProductsPage products =
                loginPage.loginValidUser("standard_user", "secret_sauce");

        CheckoutPage checkout = products
                .addFirstProductToCart()
                .openCart()
                .checkout()
                .fillCustomerInformation(
                        "Georgia",
                        "Papadopoulou",
                        "11111"
                )
                .continueCheckout();

        Assert.assertTrue(
                checkout.isOverviewVisible(),
                "Checkout overview should be visible."
        );
    }
}
