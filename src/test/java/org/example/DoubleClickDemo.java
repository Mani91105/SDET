package org.example;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.example.BaseClass;

public class DoubleClickDemo extends BaseClass{

    public static void main(String[] args) throws InterruptedException, IOException {
        invokeBrowser("chrome");
        driver.get("https://demoqa.com/buttons");
        Actions act = new Actions(driver);
        WebElement element = driver.findElement(By.id("doubleClickBtn"));
        Thread.sleep(2000);
        act.doubleClick(element).perform();
        closeBrowser();
    }

}