package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickingLink {
    static WebDriver driver;
    public static void main(String[] args) throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
        WebElement element = driver.findElement(By.linkText("Get Shortlisted by Recruiters - Take QA Skill Assessments on TechSmartHire"));
        element.click();
        Thread.sleep(2000);
        closeBrowser();
    }

    private static void closeBrowser() {
        driver.quit();
    }
}
