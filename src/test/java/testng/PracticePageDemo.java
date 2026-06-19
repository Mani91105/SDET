package testng;

import org.example.BaseClass;
import org.openqa.selenium.By;
import org.testng.annotations.*;

import org.example.BaseClass;

public class PracticePageDemo extends BaseClass{

    @BeforeMethod //executes for every test case
    public void openBrowser()
    {
        invokeBrowser("chrome");
    }

    @Test (dependsOnMethods = {"orangeHRMS"})
    public void alertDemo() throws InterruptedException
    {

        System.out.println("We are clicking on alert button");
        driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.id("alertbtn")).click();
        //handle alert
        Thread.sleep(2000);
        driver.switchTo().alert().accept();
    }

    @Test
    public void orangeHRMS() throws InterruptedException
    {

        System.out.println("We are clicking on alert button");
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        //driver.findElement(By.id("alertbtn")).click();

    }

    @AfterMethod
    public void close() throws InterruptedException
    {
        closeBrowser();
    }

}
