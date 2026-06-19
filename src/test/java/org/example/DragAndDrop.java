package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class DragAndDrop extends BaseClass{
    public static void main(String[] args) throws InterruptedException {
        invokeBrowser("edge");
        driver.navigate().to("https://demoqa.com/droppable");
        WebElement src = driver.findElement(By.id("draggable"));
        WebElement dest = driver.findElement(By.id("droppable"));
        Actions act = new Actions(driver);
//        act.dragAndDrop(src,dest).perform();
//        act.clickAndHold(src).moveToElement(dest).release().perform();
        Thread.sleep(3000);
        closeBrowser();



    }
}
