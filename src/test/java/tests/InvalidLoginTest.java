package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.LoginPage;
import utilities.WaitUtility;

public class InvalidLoginTest extends BaseClass {

    @Test
    public void invalidLogin() {

        LoginPage login = new LoginPage(driver);

        login.invalidLogin("standard_user", "wrong_password");

        WaitUtility wait = new WaitUtility(driver);
        wait.waitForElement(By.cssSelector("h3[data-test='error']"));

        String actual = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        String expected = "Epic sadface: Username and password do not match any user in this service";
        Assert.assertEquals(actual, expected);
    }
}
