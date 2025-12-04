package Pages;

import Utilities.Elementutils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
    WebDriver driver;
    private Elementutils utils;


    public Loginpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver,this);
        utils = new Elementutils(driver);
    }
}
