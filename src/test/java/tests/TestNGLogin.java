package tests;

import Utilities.WaitUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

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

        //verifyCart
        WebElement element = driver.findElement(By.className("shopping_cart_badge"));
        String Actual = element.getText();
        String Expected = "1";
        Assert.assertEquals(Actual, Expected);


        inventory.Logout();



    }

}