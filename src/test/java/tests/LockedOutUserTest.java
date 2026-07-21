package tests;

import base.BaseClass;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LockedOutUserTest extends BaseClass {
    @Test
    public void lockedOutUserTest(){
        LoginPage login = new LoginPage(driver);
        login.invalidLogin("locked_out_user","secret_sauce");
        String Actual = driver.findElement(By.xpath("//h3[@data-test='error']")).getText();
        String Expected = "Epic sadface: Sorry, this user has been locked out.";
        Assert.assertEquals(Actual,Expected);
    }
}
