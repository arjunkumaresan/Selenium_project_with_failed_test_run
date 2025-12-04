package Runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
features="@target/failed_scenarios.text",
        glue={"steps","Hooks"},
        dryRun = true,
        monochrome = false,
        plugin = {"pretty","html:target/CucumberReports/rerun.html"}




)
public class Failedtest_Runner {
}
