package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class EmptyCredentialsTest extends BaseClass {
    @Test
    public void emptyCredentialsTest(){
        LoginPage login = new LoginPage(driver);
        login.invalidLogin("","");
        String Actual = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
        String Expected = "Epic sadface: Username is required";
        Assert.assertEquals(Actual,Expected);
    }
}
