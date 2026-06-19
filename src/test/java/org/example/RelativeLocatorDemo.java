package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.locators.RelativeLocator;

import org.example.BaseClass;

public class RelativeLocatorDemo extends BaseClass{

    public static void main(String[] args) throws InterruptedException {

        try
        {
            invokeBrowser("chrome");
            driver.navigate().to("https://www.way2automation.com/way2auto_jquery/index.php");

            WebElement email = driver.findElement(RelativeLocator.with(By.tagName("input")).above(By.tagName("select")));

            WebElement city = driver.findElement(RelativeLocator.with(By.tagName("input")).below(By.tagName("select")));
            email.sendKeys("mani123@gmail.com");
            city.sendKeys("Hyderabad");
            screenShot();
        }
        catch(Exception e)
        {
            System.out.println("Page not found or screenshot does not capture ");
        }
        finally
        {
            System.out.println("We are done with try/catch block");
            closeBrowser();
        }
    }
}

