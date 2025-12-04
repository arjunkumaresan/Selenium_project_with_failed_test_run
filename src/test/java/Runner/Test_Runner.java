package Runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features/Login.feature",
        glue = "Steps",
        plugin = {"pretty","html:target/CucumberReports/CucumberReport.html",
                "rerun:target/failed_scenarios.text"}

)
public class Test_Runner {
}
