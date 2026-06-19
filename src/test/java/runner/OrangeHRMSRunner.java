package runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/feature/OrangeHRMS.feature",
        glue="stepdefinition", monochrome=true
)
public class OrangeHRMSRunner{

}
