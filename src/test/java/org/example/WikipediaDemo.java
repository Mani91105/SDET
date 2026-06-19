package org.example;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.example.BaseClass;

public class WikipediaDemo extends BaseClass{

    public static void main(String[] args) throws InterruptedException {

        try
        {

            invokeBrowser("chrome");
            driver.navigate().to("https://www.wikipedia.org/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.partialLinkText("English"))).click();
        }
        catch(Exception e)
        {

            System.out.println("Did not click on English link");

        }
        finally
        {
            System.out.println("We are done with try/catch block");
            closeBrowser();
        }
    }
}
