package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    private By username = By.name("username");
    private By password = By.name("password");
    private By loginButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        WaitUtils.waitForElementVisible(driver, username).sendKeys(user);
    }

    public void enterPassword(String pass) {
        WaitUtils.waitForElementVisible(driver, password).sendKeys(pass);
    }

    public void clickLogin() {
        WaitUtils.waitForElementVisible(driver, loginButton).click();
    }

    public boolean isDashboardDisplayed() {
        return driver.getCurrentUrl().contains("dashboard");
    }
}
