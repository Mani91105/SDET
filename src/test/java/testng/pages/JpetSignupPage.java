package testng.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;

public class JpetSignupPage {
    WebDriver driver;
    public JpetSignupPage(WebDriver driver){
        this.driver = driver;
    }
    By userId= By.xpath("//input[@name='username']");
    By password= By.xpath("//input[@name='password']");
    By confirmPassword= By.xpath("//input[@name='repeatedPassword']");
    By firstName= By.xpath("//input[@name='firstName']");
    By lastName= By.xpath("//input[@name='lastName']");
    By email= By.xpath("//input[@name='email']");
    By phone= By.xpath("//input[@name='phone']");
    By languagePref= By.xpath("//*[@id=\"jpetstore-content\"]/div[2]/div/div/form/table[3]/tbody/tr[1]/td[2]/select");
    By address1= By.xpath("//input[@name='address1']");
    By address2= By.xpath("//input[@name='address2']");
    By city= By.xpath("//input[@name='city']");
    By state= By.xpath("//input[@name='state']");
    By zip= By.xpath("//input[@name='zip']");
    By country= By.xpath("//input[@name='country']");
    By favouriteCategoryId= By.xpath("//*[@id=\"jpetstore-content\"]/div[2]/div/div/form/table[3]/tbody/tr[2]/td[2]/select");
    By listOption= By.xpath("//input[@name='listOption']");
    By bannerOption= By.xpath("//input[@name='bannerOption']");
    By submit = By.xpath("//button[@class='btn btn-success']");
    static String uId="Mps2k";
    static String pswd = "Mani123";
    public void setUserId(){
        driver.findElement(userId).sendKeys(uId);
    }
    public void setPassword(){
        driver.findElement(password).sendKeys(pswd);
    }
    public void setConfirmPassword(){
        driver.findElement(confirmPassword).sendKeys("Mani123");
    }
    public void setFirstName(){
        driver.findElement(firstName).sendKeys("Manikanta");
    }
    public void setLastName(){
        driver.findElement(lastName).sendKeys("Swamy");
    }
    public void setEmail(){
        driver.findElement(email).sendKeys("mani123@gmail.com");
    }
    public void setPhone(){
        driver.findElement(phone).sendKeys("8765943215");
    }
    public void  setLanguagePref(){
        driver.findElement(languagePref).sendKeys("English");
        driver.findElement(languagePref).sendKeys(Keys.ENTER);
    }
    public void setAddress1(){
        driver.findElement(address1).sendKeys("Madhapur");
    }
    public void setAddress2(){
        driver.findElement(address2).sendKeys("Hyderabad");
    }
    public void setCity(){
        driver.findElement(city).sendKeys("Hyderabad");
    }
    public void setState(){
        driver.findElement(state).sendKeys("Telangana");
    }
    public void setZip(){
        driver.findElement(zip).sendKeys("500081");
    }
    public void setCountry(){
        driver.findElement(country).sendKeys("India");
    }
    public void setFavouriteCategoryId(){
        driver.findElement(favouriteCategoryId).sendKeys("Dogs");
        driver.findElement(favouriteCategoryId).sendKeys(Keys.ENTER);
    }
//    public void setListOption(){
//        driver.findElement(listOption).click();
//    }
//    public void setBannerOption(){
//        driver.findElement(bannerOption).click();
//    }
    public void submit(){
        driver.findElement(submit).submit();
    }
}
