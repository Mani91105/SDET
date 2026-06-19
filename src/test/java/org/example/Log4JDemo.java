package org.example;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.logging.LogManager;
import java.util.logging.Logger;

public class Log4JDemo extends BaseClass {
//    private WebDriver driver;
    Logger logger = Logger.getLogger(Log4JDemo.class.getName());
    @BeforeClass
    public void setUp(){
        logger.info("Starting the browser");
        logger.warning("warning ahead..");
        invokeBrowser("chrome");
        logger.info("Browser launched successfully");
    }
    @Test
    public void openGoogle(){
        driver.get("https://www.google.com");
        logger.info("navgated to google");
        logger.info("page titlt : "+driver.getTitle());

    }
    @AfterClass
    public void tearDown() throws InterruptedException {
        logger.info("closing the browser");
        closeBrowser();
        logger.info("browser is closed");
    }
}
