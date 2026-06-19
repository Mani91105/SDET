package testng;

import org.example.BaseClass;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import testng.pages.HomePage;
import testng.pages.WebShopHomePage;
import testng.pages.WebShopLoginPage;

public class WebShopTC extends BaseClass {
    @BeforeTest
    public void setUp(){
        invokeBrowser("chrome");
        driver.get("https://demowebshop.tricentis.com/");
    }

    @Test
    public void homeTc() throws InterruptedException {
        WebShopHomePage home = new WebShopHomePage(driver);
        home.clickLogin();
        WebShopLoginPage login = new WebShopLoginPage(driver);
        login.enterEmail();
        login.enterPassword();
    }
    @AfterTest
    public void closing() throws InterruptedException {
        Thread.sleep(2000);
        closeBrowser();
    }
}
