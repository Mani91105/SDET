package org.example;

import java.io.File;
import java.io.IOException;

import java.nio.file.StandardCopyOption;
import java.time.Duration;

import com.google.common.io.Files;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {

        public static WebDriver driver;

        public static void invokeBrowser(String browser)
        {
                if(browser.equalsIgnoreCase("Chrome"))
                {

                        driver = new ChromeDriver();
                        driver.manage().window().maximize();//maximize the window
                        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                }
                else if(browser.equalsIgnoreCase("EDGE"))
                {

                        driver = new EdgeDriver();
                        driver.manage().window().maximize();//maximize the window
                        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                }
                else if(browser.equalsIgnoreCase("firefox"))
                {

                        driver = new FirefoxDriver();

                        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                }
        }

        //close browser
        public static void closeBrowser() throws InterruptedException
        {
                Thread.sleep(2000);
                driver.quit();
        }

        public static void screenShot() throws IOException
        {
                File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
                Files.copy(src, new File("./screenshotss/"+"screenshot-"+System.currentTimeMillis()+".png"));
//                Files.copy(src, new File("./screenshotss/"+"screenshot"+".jpg"));

        }
}



