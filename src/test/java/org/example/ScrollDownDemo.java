package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ScrollDownDemo extends BaseClass{
    public static void main(String[] args) throws InterruptedException {
        invokeBrowser("chrome");
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        JavascriptExecutor jse = (JavascriptExecutor) driver;
//        jse.executeScript("window.scrollBy(0,500)");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement element = driver.findElement(By.linkText("REST API"));
        jse.executeScript("arguments[0].scrollIntoView(true)",element);
        element.click();
        Thread.sleep(2000);
        closeBrowser();
    }
}
