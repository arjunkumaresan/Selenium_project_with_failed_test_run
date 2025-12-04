package Utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Elementutils {

    WebDriver driver;

    public Elementutils(WebDriver driver)
    {
        this.driver = driver;
    }
public WebElement Waitforelement(WebElement element,long durationofseconds)
{
    WebElement webelement = null;
    try{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(durationofseconds));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    catch(Throwable e)
    {
        e.printStackTrace();
    }
   return webelement;
}

public void clickonloginmenu(WebElement element,long durationinseconds)
{
WebElement webelement = Waitforelement(element,durationinseconds);
webelement.click();
}

}

