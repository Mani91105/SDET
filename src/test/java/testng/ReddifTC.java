package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import testng.pages.HomePage;
import testng.pages.LoginPage;
import org.example.BaseClass;

public class ReddifTC extends BaseClass{

    //WebDriver driver;
    HomePage rhp;
    LoginPage rlp;

    @BeforeMethod
    public void setUp()
    {
        invokeBrowser("chrome");
    }

    @Test
    public void rediffTC1() throws InterruptedException
    {
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        rlp = new LoginPage(driver);//calling the home page class
        rlp.userName().sendKeys("admin");
        rlp.password().sendKeys("admin123");
        Thread.sleep(2000);
        rlp.rediffHome().click();//link-> Home page

        //How to perform actions on home page
        rhp = new HomePage(driver);
        rhp.news().click();//click the new link
        Thread.sleep(2000);
    }

    @Test
    public void rediffTC2() throws InterruptedException
    {
        driver.get("https://www.rediff.com/");
        //How to perform actions on home page
        rhp = new HomePage(driver);
        rhp.news().click();//click the new link
        Thread.sleep(2000);
        //redifflogin page
        driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
        rlp = new LoginPage(driver);//calling the home page class
        rlp.userName().sendKeys("admin");
        rlp.password().sendKeys("admin123");
        Thread.sleep(2000);
        rlp.rediffHome().click();//link-> Home page
    }

    @AfterMethod
    public void tearDown() throws InterruptedException
    {
        closeBrowser();
    }

}

