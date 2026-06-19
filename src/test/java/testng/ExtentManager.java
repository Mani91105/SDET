package testng;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.Test;

public class ExtentManager {
    static ExtentReports extent;
    @Test
    public static ExtentReports createExtentReport(){
        ExtentSparkReporter reporter = new ExtentSparkReporter("./Reports/ExtentReport.html");


        //Attach the report to extent Reports
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester", "Wipro");
        extent.setSystemInfo("Browser", "chrome");

        return extent ;
    }
    public static ExtentReports createExtentReport1(){
        ExtentSparkReporter reporter = new ExtentSparkReporter("./Reports/ExtentReport1.html");


        //Attach the report to extent Reports
        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester", "Wipro");
        extent.setSystemInfo("Browser", "chrome");

        return extent ;
    }
}
