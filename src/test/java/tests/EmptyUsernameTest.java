package tests;

import base.BaseClass;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class EmptyUsernameTest extends BaseClass {
    @Test
    public void emptyUsernameTest(){
        LoginPage login = new LoginPage(driver);
        login.invalidLogin("","secret_sauce");
        String Actual = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
        String Expected = "Epic sadface: Username is required";
        Assert.assertEquals(Actual,Expected);
    }
}
