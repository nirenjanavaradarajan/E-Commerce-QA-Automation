package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    WebDriver driver;
    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }
    public void addToCart() {

        driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();

    }
    public void Logout() throws InterruptedException{
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("logout_sidebar_link")).click();
    }
}
