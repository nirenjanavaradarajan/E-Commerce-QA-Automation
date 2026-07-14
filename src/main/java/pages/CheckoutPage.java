package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }

    public void enterDetails() {

        driver.findElement(By.id("first-name")).sendKeys("Nirenjana");
        driver.findElement(By.id("last-name")).sendKeys("JV");
        driver.findElement(By.id("postal-code")).sendKeys("600001");

        driver.findElement(By.id("continue")).click();
    }

    public void finishOrder() {
        driver.findElement(By.id("finish")).click();
    }
}