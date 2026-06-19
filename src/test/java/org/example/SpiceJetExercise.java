package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SpiceJetExercise extends BaseClass{
    public static void main(String[] args) throws InterruptedException {
        invokeBrowser("chrome");
        driver.get("https://book.spicejet.com/");
//        WebElement from = driver.findElement(By.id("ControlGroupSearchView_AvailabilitySearchInputSearchVieworiginStation1_CTXT"));
//        from.sendKeys("Hyderabad");
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("")));
        WebElement currency = driver.findElement(By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_DropDownListCurrency"));
        Select sel = new Select(currency);
        sel.selectByVisibleText("EUR");
        Thread.sleep(2000);
        closeBrowser();
        WebElement ch = driver.findElement(By.id("ControlGroupSearchView_AvailabilitySearchInputSearchView_SeniorCitizen"));
        System.out.println(ch.isSelected());
    }
}
