package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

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

    public void removeFromCart() {
        driver.findElement(By.id("remove-sauce-labs-onesie")).click();
    }

    public void sortHighToLow() {

        WebElement dropdown = driver.findElement(By.className("product_sort_container"));

        Select select = new Select(dropdown);

        select.selectByVisibleText("Price (high to low)");
    }
}
