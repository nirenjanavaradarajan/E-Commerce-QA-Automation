package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CheckoutWithoutLastNameTest extends BaseClass {
    @Test
    public void checkoutWithoutLastNameTest() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login();
        Thread.sleep(3000);

        InventoryPage product = new InventoryPage(driver);
        product.addToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();
        cart.clickCheckout();

        CheckoutPage withoutLastName = new CheckoutPage(driver);
        withoutLastName.enterDetails("Nirenjana", "", "631502");

        String actual = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        String expected = "Error: Last Name is required";
        Assert.assertEquals(actual, expected);
    }
}
