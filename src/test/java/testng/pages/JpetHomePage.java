package testng.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JpetHomePage {
    WebDriver driver;
    public JpetHomePage(WebDriver driver){
        this.driver = driver;
    }
    By signup = By.xpath("//a[@class='btn btn-secondary']");
    By signin = By.xpath("//a[@class='btn btn-outline-light me-2']");
    public void clickSignup(){
        driver.findElement(signup).click();
    }
    public void clickSignin(){
        driver.findElement(signin).click();
    }

}
