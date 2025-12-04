package Utilities;

import com.sun.jdi.request.DuplicateRequestException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;

public class Driverfactory {
static WebDriver driver = null;

public static WebDriver initializebrowser(String browsername)
{
    if(browsername.equals("chrome"))
    {
        driver = new ChromeDriver();
    }
    else if (browsername.equals("firefox"))
    {
        driver= new FirefoxDriver();
    }
    driver.manage().deleteAllCookies();
    driver.manage().window().maximize();
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Commonutils.PAGE_LOAD_TIME));
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Commonutils.IMPLICIT_WAIT_TIME));

    return driver;
}
public static WebDriver getDriver()
{
    return driver;
}
}
