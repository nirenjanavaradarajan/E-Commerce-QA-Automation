package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utilities.WaitUtility;

public class VerifyCartTest extends BaseClass {
    @Test
    public void verifyCartTest() throws InterruptedException{
        LoginPage login = new LoginPage(driver);
        login.login();
        Thread.sleep(3000);

        InventoryPage cart = new InventoryPage(driver);
        cart.addToCart();

        WaitUtility wait = new WaitUtility(driver);
        wait.waitForElement(By.className("shopping_cart_badge"));

        String Actual = driver.findElement(By.className("shopping_cart_badge")).getText();
        String Expected = "1";
        Assert.assertEquals(Actual,Expected);
    }
}
