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
        Thread.sleep(3000);


        //verifyLogin
        String actualTitle = driver.getTitle();
        String expectedTitle = "Swag Labs";
        Assert.assertEquals(actualTitle, expectedTitle);


        InventoryPage inventory  = new InventoryPage(driver);
        inventory.addToCart();

        CartPage cart = new CartPage(driver);
        cart.openCart();

        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);

        checkout.enterDetails("Nirenjana","JV","6315032");

        checkout.finishOrder();
        Thread.sleep(2000);

        String actual = driver.findElement(By.className("complete-header")).getText();
        String expected = "Thank you for your order!";

        Assert.assertEquals(actual, expected);

        driver.findElement(By.id("back-to-products")).click();


        inventory.Logout();




    }

}