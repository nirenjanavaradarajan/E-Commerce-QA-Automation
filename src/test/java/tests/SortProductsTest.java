package tests;

import base.BaseClass;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class SortProductsTest extends BaseClass {

    @Test
    public void sortProductsTest() throws InterruptedException{

        LoginPage login = new LoginPage(driver);
        login.login();
        Thread.sleep(3000);

        InventoryPage inventory = new InventoryPage(driver);
        inventory.sortHighToLow();


    }
}
