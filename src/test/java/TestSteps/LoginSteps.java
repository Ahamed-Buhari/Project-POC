package TestSteps;

import configs.Configreader;
import drivers.DriverFactory;
import drivers.DriverManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.Login;
import pages.Dashboard;

public class LoginSteps {

    WebDriver driver;
    Login login;
    Dashboard dashboard;

    @Given("User opens chrome browser")
    public void user_opens_chrome_browser() {
        driver = DriverFactory.initDriver();
        DriverManager.setDriver(driver);
        login = new Login(driver);
        dashboard = new Dashboard(driver);
    }

    @And("User navigates to HireAccel login page")
    public void user_navigates_to_login_page() {
        driver.get(Configreader.getProperty("URL"));
    }

    @When("User enters email id {string}")
    public void user_enters_email(String email) {
        login.enterEmail(email);
    }

    @And("User enters password {string}")
    public void user_enters_password(String password) {
        login.enterPassword(password);
    }

    @And("User clicks login button")
    public void user_clicks_login() {
        login.clickLogin();
    }

    @Then("User should see HR dashboard")
    public void verify_dashboard() {
        dashboard.verifyDashboard();
        try { Thread.sleep(3000); } catch (Exception e) {}
        DriverManager.quitDriver();
    }
}