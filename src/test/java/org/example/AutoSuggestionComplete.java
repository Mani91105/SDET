package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AutoSuggestionComplete extends BaseClass{
    public static void main(String[] args) throws InterruptedException {
        invokeBrowser("chrome");
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement element = driver.findElement(By.id("autocomplete"));
        element.sendKeys("aus");
        Thread.sleep(3000);
        element.sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER);
        closeBrowser();

    }
}
