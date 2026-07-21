package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class RemoveCartTest extends BaseClass {

    @Test
    public void removeCartTest() throws InterruptedException{
        LoginPage login = new LoginPage(driver);
        login.login();
        Thread.sleep(3000);

        InventoryPage cart = new InventoryPage(driver);
        cart.addToCart();
        cart.removeFromCart();

        String Actual = driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).getText();
        String Expected = "Add to cart";
        Assert.assertEquals(Actual,Expected);
    }
}
