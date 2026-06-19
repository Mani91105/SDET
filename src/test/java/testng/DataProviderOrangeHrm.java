package testng;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.example.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import testng.ExtentManager;

import java.io.IOException;
import java.time.Duration;

public class DataProviderOrangeHrm extends BaseClass {
    @DataProvider(name="LoginData")
    public Object[][] data(){
        return new Object[][]{
                {"Admin","admin123"},
                {"User","user123"}
        };
    }
    ExtentReports extent;
    ExtentTest test;
    @BeforeTest
    public void setUp(){
        extent = ExtentManager.createExtentReport1();
        test = extent.createTest("Orange Hrm Login Test");
        invokeBrowser("chrome");
        test.pass("Browser is ready");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.pass("Orange Hrm log in page");
    }

    @Test(dataProvider = "LoginData")
    public void login(String username,String password) throws IOException, InterruptedException {

        driver.findElement(By.name("username")).sendKeys(username);
        test.pass("Username entered");
        driver.findElement(By.name("password")).sendKeys(password);
        test.pass("Password entered");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
        test.pass("Log in Success");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")));
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")).click();
        Thread.sleep(3000);
        screenShot();
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a")).click();
        test.pass("Logout done");
    }
    @AfterTest
    public void closeReport() throws InterruptedException, IOException {
        extent.flush();

        closeBrowser();
    }
}
