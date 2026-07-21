package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.WaitUtility;

public class LoginPage {

    WebDriver driver;

    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login() throws InterruptedException{
        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginButton.click();
    }
    public void invalidLogin(String user, String pass) {

        username.sendKeys(user);
        password.sendKeys(pass);
        loginButton.click();

    }
}