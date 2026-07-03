package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ChromeTest {

    @Test
    public void openChrome() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/droppable");

        driver.manage().window().maximize();


        WebElement element = driver.findElement(By.id("draggable"));
        WebElement icon = driver.findElement(By.id("droppable"));

        Thread.sleep(3000);

        Actions action = new Actions(driver);
        action.dragAndDrop(element,icon).perform();

        Thread.sleep(3000);

        WebElement text = driver.findElement(By.id("droppable"));
        System.out.println(text.getText());


        driver.quit();
    }
}