package org.example;
import org.example.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SelectionDemo extends BaseClass{
    public static void main(String[] args) throws InterruptedException {
        invokeBrowser("edge");
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement select = driver.findElement(By.id("dropdown-class-example"));
        Select sel = new Select(select);
        sel.selectByVisibleText("Option1");
        List<WebElement> list = sel.getOptions();
        for(WebElement element:list){
            System.out.println(element.getText());;
        }
        closeBrowser();
    }

}
