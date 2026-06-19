package testng;

import org.example.BaseClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersDemo extends BaseClass {
    @Test
    public  void login(){
        invokeBrowser("chrome");
    }
    @Parameters({"browser"})//xml
    @Test
    public void orangeDemo(String browser)
    {
        invokeBrowser(browser);
        driver.get("https://www.google.com");
    }
}
