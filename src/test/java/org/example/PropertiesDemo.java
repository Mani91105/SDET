package org.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;


public class PropertiesDemo extends BaseClass{

    public static void main(String[] args) throws IOException, InterruptedException {
        // Read the data from properties file
        FileInputStream fis = new FileInputStream("./src/test/java/util/data.properties");
        Properties prop = new Properties();//properties object
        prop.load(fis);
        String browser = prop.getProperty("browser");
        System.out.println(browser);
        System.out.println(prop.getProperty("userName"));
        System.out.println(prop.getProperty("password"));
        System.out.println(prop.getProperty("url"));

        //invoke and enter the url
        invokeBrowser(browser);
        driver.get(prop.getProperty("url"));
        driver.findElement(By.name("username")).sendKeys(prop.getProperty("userName"));
        driver.findElement(By.name("password")).sendKeys(prop.getProperty("password"));
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        System.out.println("you are in orangehrm");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p")).click();

        driver.findElement(By.linkText("Logout")).click();
        Thread.sleep(2000);
        closeBrowser();
        //validation

    }

}
