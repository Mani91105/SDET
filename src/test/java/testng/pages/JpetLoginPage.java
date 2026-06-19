package testng.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import testng.pages.JpetSignupPage;
public class JpetLoginPage  {
    WebDriver driver;
    public JpetLoginPage(WebDriver driver){
        this.driver = driver;
    }
    By username = By.id("username");
    By password = By.id("password");
    By btnLogin = By.xpath("//button[@class='btn btn-primary']");
    public void enterUsername(){
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(JpetSignupPage.uId);
    }
    public void enterPassword(){
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(JpetSignupPage.pswd);
    }
    public void clickLogin(){
        driver.findElement(btnLogin).submit();
    }



}
