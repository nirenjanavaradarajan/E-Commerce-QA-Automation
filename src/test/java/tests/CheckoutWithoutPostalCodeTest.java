package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CheckoutWithoutPostalCodeTest extends BaseClass {
    @Test
    public void checkoutWithoutPostalCodeTest() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login();
        Thread.sleep(3000);

        InventoryPage product = new InventoryPage(driver);
        product.addToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();
        cart.clickCheckout();

        CheckoutPage withoutPostalCode = new CheckoutPage(driver);
        withoutPostalCode.enterDetails("Nirenjana", "JV", "");

        String actual = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        String expected = "Error: Postal Code is required";
        Assert.assertEquals(actual, expected);
    }
}
