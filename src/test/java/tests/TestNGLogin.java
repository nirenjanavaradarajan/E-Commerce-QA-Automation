package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

public class TestNGLogin extends BaseClass {

    @Test
    public void mission1() throws InterruptedException {

        LoginPage login = new LoginPage(driver);
        login.login();

        //verifyLogin
        String actualTitle = driver.getTitle();
        String expectedTitle = "Swag Labs";
        Assert.assertEquals(actualTitle, expectedTitle);
        Thread.sleep(3000);


        InventoryPage inventory  = new InventoryPage(driver);
        inventory.addToCart();
        Thread.sleep(3000);

        CartPage cart = new CartPage(driver);
        cart.openCart();
        Thread.sleep(2000);

        cart.clickCheckout();
        Thread.sleep(2000);

        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.enterDetails();
        Thread.sleep(2000);

        checkout.finishOrder();
        Thread.sleep(2000);

        String actual = driver.findElement(By.className("complete-header")).getText();
        String expected = "Thank you for your order!";

        Assert.assertEquals(actual, expected);

        driver.findElement(By.id("back-to-products")).click();


        inventory.Logout();




    }

}