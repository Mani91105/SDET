package stepdef;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HRMSSteps {
    WebDriver driver =Hooks.driver;
    @Given("User is on HRMSLogin page")
    public void user_is_on_hrms_login_page() {
        System.out.println("invoke the browser");
//	    driver = new ChromeDriver();
//	    driver.manage().window().maximize();
//	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @When("User enters username as {string} and {string}")
    public void user_enters_username_as_and(String name, String password) throws InterruptedException {

        driver.findElement(By.name("username")).sendKeys(name);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }


    @Then("user should be able to login if valid credentials are passed")
    public void user_should_be_able_to_login_if_valid_credentials_are_passed() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            boolean DashboardLoaded = wait.until(
                    ExpectedConditions.urlContains("dashboard"));
            Thread.sleep(3000);
            System.out.println("Login Successful");

            Assert.assertTrue(DashboardLoaded, "Login should be successful");

        } catch (Exception e) {

            System.out.println(" Login Failed");

            Assert.fail("Login failed due to invalid credentials");

        }
    }


}
