package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/feature/HRMS.feature",
        glue={"stepdef","hooks"}, monochrome=true,
        tags="@login",
        plugin= {"pretty","html:target/HRMS2.html"}
)
public class HRMSRunner{

}
