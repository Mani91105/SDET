package stepdefinition;


import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import testng.pages.JpetShoppingPage;

import java.util.Objects;

public class JpetSteps{
    static WebDriver driver = Hooks.driver;
    static JavascriptExecutor js;


    public JpetSteps() {
    }


    @Given("user is on jpet store sign in page")
    public void user_is_on_jpet_store_sign_in_page() {
        // Write code here that turns the phrase above into concrete actions
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://jpetstore.aspectran.com/account/signonForm");

    }
    @When("user enters valid Mps2k and Mani123")
    public void user_enters_valid_mps2k_and_mani123() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions

        driver.findElement(By.name("username")).clear();
        driver.findElement(By.name("username")).sendKeys("Mps2k");

        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys("Mani123");
        js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();

    }
    @Then("user should login successfully")
    public void user_should_login_successfully() {
        // Write code here that turns the phrase above into concrete actions

        boolean status = Objects.requireNonNull(driver.getPageSource()).contains("Welcome");
        if (!status) {
            throw new RuntimeException("Login failed");
        }

    }
    @Then("user should select category")
    public void user_should_select_category() {
        // Write code here that turns the phrase above into concrete actions
        JpetShoppingPage page = new JpetShoppingPage(driver);
        page.clickOnDogs();
    }
    @Then("user should select breed")
    public void user_should_select_breed() {
        // Write code here that turns the phrase above into concrete actions
        JpetShoppingPage page = new JpetShoppingPage(driver);
        page.clickOnBreed();
    }
    @Then("user select add to cart")
    public void user_select_add_to_cart() {
        // Write code here that turns the phrase above into concrete actions
        JpetShoppingPage page = new JpetShoppingPage(driver);
        page.clickOnAddToCart();
    }
    @Then("user should procced to check out")
    public void user_should_procced_to_check_out() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        JpetShoppingPage page = new JpetShoppingPage(driver);
        js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);
        page.clickOnProceedToCheckout();
    }
    @Then("user should continue and confirm the order")
    public void user_should_continue_and_confirm_the_order() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        JpetShoppingPage page = new JpetShoppingPage(driver);
        js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,1500)");
        Thread.sleep(2000);
        page.clickContinue();
        js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,1500)");
        Thread.sleep(2000);
        page.clickConfirm();
//        Thread.sleep(2000);
//        driver.quit();
    }
}
