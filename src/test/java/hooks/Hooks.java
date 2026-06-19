package hooks;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import com.google.common.io.Files;

public class Hooks {

    public static WebDriver driver;

    @Before
    public void setup() {

        System.out.println("Launching browser...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jpetstore.aspectran.com/account/signonForm");
    }

    @After
    public void tearDown(Scenario scenaro) throws InterruptedException, IOException
    {
        //capture the screen shot upon failure--> develop
//        if(scenaro.isFailed()) {
//            File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//            Files.copy(src, new File("./screenshotss/"+"screenshot-"+System.currentTimeMillis()+".png"));
//        }
        System.out.println("Closing the browser..");
        Thread.sleep(4000);
        driver.quit();
    }
}