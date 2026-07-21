package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class EmptyPasswordTest extends BaseClass {
    @Test
    public void emptyPasswordTest(){
        LoginPage login = new LoginPage(driver);
        login.invalidLogin("standard_user","");
        String actual = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        String expected = "Epic sadface: Password is required";
        Assert.assertEquals(actual,expected);
    }
}
