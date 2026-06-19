package testng;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.example.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import testng.pages.JpetHomePage;
import testng.pages.JpetLoginPage;
import testng.pages.JpetShoppingPage;
import testng.pages.JpetSignupPage;

import java.time.Duration;
import java.util.logging.Logger;

public class JpetTC extends BaseClass {
    static JavascriptExecutor js;
    Logger logger = Logger.getLogger(JpetTC.class.getName());
    ExtentSparkReporter reporter = new ExtentSparkReporter("./Reports/JpetReport.html");
    ExtentReports extent = new ExtentReports();
    ExtentTest test;

    @BeforeTest
    public void setUp() {
        extent.attachReporter(reporter);
        test = extent.createTest("Starting jpet demo app");
        invokeBrowser("edge");
    }
    @Test(priority = 0)
    public void homePage() throws InterruptedException {

        driver.get("https://jpetstore.aspectran.com/");
        JpetHomePage home = new JpetHomePage(driver);
//        home.clickSignup();
//    }
//    @Test(priority = 1,enabled = false)
//    public void signUp(){
//        driver.get("https://jpetstore.aspectran.com/account/newAccountForm");
//        JpetSignupPage signup = new JpetSignupPage(driver);
//        signup.setUserId();
//        signup.setPassword();
//        signup.setConfirmPassword();
//        signup.setFirstName();
//        signup.setLastName();
//        signup.setEmail();
//        signup.setPhone();
//        signup.setAddress1();
//        signup.setAddress2();
//        signup.setCity();
//        signup.setState();
//        signup.setZip();
//        signup.setCountry();
//        signup.setLanguagePref();
//        signup.setFavouriteCategoryId();
//        signup.setListOption();
//        signup.setBannerOption();
//        signup.submit();
//    }
//    @Test(priority = 2)
//    public void signIn(){
        extent.createTest("Log in page test");
        logger.info("entering log in page credentials ");
        home.clickSignin();
//        driver.get("https://jpetstore.aspectran.com/account/signonForm");
        JpetLoginPage login = new JpetLoginPage(driver);
        login.enterUsername();
        login.enterPassword();
        login.clickLogin();
        test.pass("Log in successfull");
//    }
//    @Test(priority = 3)
//    public void shopping() throws InterruptedException {
//        driver.get("https://jpetstore.aspectran.com/");
        JpetShoppingPage shop = new JpetShoppingPage(driver);
        extent.createTest("Selection test");
        logger.info("select category and procced to cart");
        shop.clickOnDogs();
        Thread.sleep(5);
        shop.clickOnBreed();
        shop.clickOnAddToCart();
        shop.setQuantity();
        shop.clickOnUpdateCart();
        test.pass("selection done");
        js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);
        extent.createTest("checkout test");
        logger.info(" do checkout ");
        shop.clickOnProceedToCheckout();
        js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,1000)");
        Thread.sleep(2000);
        shop.clickContinue();
        test.pass("checkout done");
        js.executeScript("window.scrollBy(0,1500)");
        extent.createTest("order test");
        logger.info("place order");
        Thread.sleep(2000);
        shop.clickConfirm();
        test.pass("order placed successfully");



//    }
    }
    @AfterTest

    public void tearDown() throws InterruptedException {
        extent.flush();
        closeBrowser();
    }
}
