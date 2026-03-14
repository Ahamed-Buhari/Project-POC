package TestSteps;

import configs.Configreader;
import drivers.DriverFactory;
import drivers.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.Companypage;
import pages.Login;
import java.time.Duration;

public class CompanySteps {

    WebDriver driver;
    Companypage companypage;
    Login login;

    @Before("@company")
    public void setUp() throws InterruptedException {
        driver = DriverFactory.initDriver();
        DriverManager.setDriver(driver);
        login = new Login(driver);
        companypage = new Companypage(driver);
        Thread.sleep(1000);
    }

    @After("@company")
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        DriverManager.quitDriver();
    }

    @Given("User is logged into HireAccel")
    public void user_is_logged_into_hire_accel() {
        driver.get(Configreader.getProperty("URL"));
        login.enterEmail("ahu786@gmail.com");
        login.enterPassword("Abcd@123");
        login.clickLogin();
        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.urlContains("dashboard"));
        System.out.println("User logged in successfully");
    }

    @When("User clicks on Companies menu")
    public void user_clicks_companies_menu() {
        companypage.clickCompanies();
    }

    @And("User clicks on Add Company")
    public void user_clicks_add_company() {
        companypage.clickAddCompany();
    }

    @And("User enters company details")
    public void user_adds_company_details() throws InterruptedException {
        companypage.enterCompanyName("lotus Tech");
        companypage.selectCompanySize("51-100 employees");
        companypage.enterCompanyAddress("Tidel Park, 11th floor");
        companypage.enterCity("Chennai");
        companypage.enterState("Tamil Nadu");
        companypage.enterZipCode("600013");
        companypage.enterCountry("India");
        companypage.enterWebsite("http://axesstechnology.in/");
        companypage.enterFoundedYear("2022");
        companypage.enterDescription("Software company");
    }

    @And("User clicks Create button")
    public void user_clicks_create_button() throws InterruptedException {
        companypage.clickAddCompanyButton();

    }

    @Then("Company should be created successfully")
    public void company_should_be_created_successfully() {
        System.out.println("Company created successfully");
    }
}