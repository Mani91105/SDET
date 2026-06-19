package testng.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebShopLoginPage {
    WebDriver driver;
    public WebShopLoginPage(WebDriver driver) {
        this.driver=driver;
    }
    By email = By.xpath("//input[@class='email']");
    By pswd = By.xpath("//input[@class='password']");
    public void enterEmail(){
        driver.findElement(email).sendKeys("mani13@gmail.com");
    }
    public void enterPassword(){
        driver.findElement(pswd).sendKeys("mani@123");

    }
}
