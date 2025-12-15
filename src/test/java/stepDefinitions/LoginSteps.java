package stepDefinitions;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import Pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;
   

    @Given("User is on OrangeHRM login page")
    public void user_is_on_login_page() {
        driver = DriverFactory.getDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage = new LoginPage(driver);
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("User clicks on login button")
    public void user_clicks_login() {
        loginPage.clickLogin();
    }

    @Then("User should see dashboard page")
    public void user_logged_in_successfully() {
        Assert.assertTrue(loginPage.isDashboardDisplayed(), "Login failed");
        DriverFactory.quitDriver();
    }
}
