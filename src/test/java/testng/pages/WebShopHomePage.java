package testng.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebShopHomePage {
    WebDriver driver;
    public WebShopHomePage(WebDriver driver){
        this.driver=driver;
    }
    By loginBtn = By.xpath("//a[@class='ico-login']");
    public void clickLogin(){
        driver.findElement(loginBtn).click();
    }
}
