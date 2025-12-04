package Pages;

import Utilities.Elementutils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {

    private Elementutils utils;
    WebDriver driver;

    public Homepage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver,this);
        utils = new Elementutils(driver);
    }
    @FindBy(linkText = "Log in")
    WebElement login_link;

   public Loginpage loginoption()
   {
       utils.clickonloginmenu(login_link,15);
       return new Loginpage(driver);
   }
}
