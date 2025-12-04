package Steps;

import Pages.Homepage;
import Pages.Loginpage;
import Utilities.Driverfactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Login_test {


    WebDriver driver;
    private Homepage homepage;
    private Loginpage loginpage;

    @Given("User is an login page")
    public void user_is_an_login_page() {
        driver = Driverfactory.getDriver();
        homepage = new Homepage(driver);
        loginpage = homepage.loginoption();
    }
    @When("User enter the username {string}")
    public void user_enter_the_username(String string) {

    }
    @When("User enter the password {string}")
    public void user_enter_the_password(String string) {

    }
    @When("User click the login button")
    public void user_click_the_login_button() {

    }
    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() {

    }


}
