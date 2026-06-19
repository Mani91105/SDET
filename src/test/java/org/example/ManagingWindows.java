package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

public class ManagingWindows extends BaseClass{
    public static void main(String[] args) throws InterruptedException {
        invokeBrowser("chrome");
        driver.get("https://accounts.google.com/v3/signin/identifier?amp%3Bcontinue=https%3A%2F%2Fmyaccount.google.com%3Futm_source%3Daccount-marketing-page%26utm_medium%3Dgo-to-account-button%26gar%3DWzEzMywiMjM2NzM2Il0%26sl%3Dtrue&dsh=S388344690%3A1779944465915482&service=accountsettings&flowName=GlifWebSignIn&flowEntry=ServiceLogin&ifkv=AWa2Pat4J_8t_-SF2oQEHCM1FBKIra13Yc1FciYzBXl-p8DuG1MCUoLmJd7eWFHAf2uIciNGZ3Yy");
        System.out.println(driver.getTitle());

        WebElement help = driver.findElement(By.linkText("Help"));
        WebElement privacy = driver.findElement(By.linkText("Privacy"));
        WebElement terms = driver.findElement(By.linkText("Terms"));

        help.click();
        privacy.click();
        terms.click();
        Set<String> hIds = driver.getWindowHandles();
        Iterator<String> it = hIds.iterator();
        String parent = it.next();
        String helpPage = it.next();
        String privacyPage = it.next();
        String termsPage = it.next();



        // moving to help page
        driver.switchTo().window(helpPage);
        Thread.sleep(6000);
        System.out.println(driver.getTitle());
        // going back to parent page
        driver.switchTo().window(parent);
        Thread.sleep(3000);
        System.out.println(driver.getTitle());
//        WebElement privacy = driver.findElement(By.linkText("Privacy"));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
//        // moving to privacy page
//        privacy.click();
//        String privacyPage = driver.getWindowHandle();

//      moving to privacy page
        driver.switchTo().window(privacyPage);
        Thread.sleep(6000);
        System.out.println(driver.getTitle());
        // coming back to parent page
        driver.switchTo().window(parent);
        Thread.sleep(3000);
        System.out.println(driver.getTitle());
        // moving to terms page
        driver.switchTo().window(termsPage);
        Thread.sleep(6000);
        System.out.println(driver.getTitle());
        // coming back to parent page
        driver.switchTo().window(parent);
        Thread.sleep(3000);
        System.out.println(driver.getTitle());

        closeBrowser();
    }
}






