package Hooks;


import Utilities.ConfigReader;
import Utilities.Driverfactory;
import com.fasterxml.jackson.databind.annotation.JsonAppend;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.util.Properties;

public class Hooks {
public static WebDriver driver=Driverfactory.getDriver();

@Before
public void setup()
{
    Properties prop = new ConfigReader().initializeproperties();
    driver = Driverfactory.initializebrowser(prop.getProperty("browser"));
    driver.get(prop.getProperty("url"));
}

@After
public void teardown(Scenario scenario)
{
    String scenarioname = scenario.getName().replaceAll(" "," ");
    if(scenario.isFailed())
    {
        byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot,"image/png",scenarioname);

    }
    driver.quit();
}
}
