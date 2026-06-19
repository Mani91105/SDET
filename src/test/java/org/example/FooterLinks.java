package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FooterLinks {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.wikipedia.org/");
        List<WebElement> elements = driver.findElements(By.xpath("//footer//a"));
        for(WebElement element :elements){
            System.out.println(element.getAttribute("href"));
            if(element.getAttribute("href").equalsIgnoreCase("https://meta.wikimedia.org/")){
//
                element.click();
            }
            else System.out.println("Suggestion not found");
        }
        driver.close();
    }
}
