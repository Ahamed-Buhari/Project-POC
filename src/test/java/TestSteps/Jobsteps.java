package TestSteps;

import configs.Configreader;
import drivers.DriverFactory;
import drivers.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.Jobpage;
import pages.Login;

public class Jobsteps {

    WebDriver driver;
    Jobpage jobpage;
    Login login;

    @Before("@job")
    public void setUp() throws InterruptedException {
        driver = DriverFactory.initDriver();
        DriverManager.setDriver(driver);
        login = new Login(driver);
        jobpage = new Jobpage(driver);
        Thread.sleep(1000);
    }

    @After("@job")
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        DriverManager.quitDriver();
    }

    @Given("User is logged into HireAccel for job")
    public void user_is_logged_into_hireaccel_for_job() throws InterruptedException {
        driver.get(Configreader.getProperty("URL"));
        login.enterEmail("ahu786@gmail.com");
        login.enterPassword("Abcd@123");
        login.clickLogin();
        Thread.sleep(3000);
        System.out.println("User logged in successfully");
    }

    @When("User clicks on Jobs menu")
    public void user_clicks_jobs_menu() {
        jobpage.openJobsModule();
    }

    @And("User clicks on Post New Job")
    public void user_clicks_post_new_job() {
        jobpage.clickPostNewJob();
    }

    @And("User enters job details")
    public void user_enters_job_details() {
        jobpage.enterJobTitle("Automation Test Engineer");
        jobpage.enterLocation("Chennai");
        jobpage.selectCompany("lotus Tech");
        jobpage.selectJobType("Full-time");
        jobpage.selectWorkType("Hybrid");
        jobpage.enterMinExp("2");
        jobpage.enterMaxExp("5");
        jobpage.enterOpenings("3");
        jobpage.selectHiringTimeline("1-2 weeks");
        jobpage.enterDescription("Looking for Selenium automation tester");
        jobpage.enterSkills("Selenium, Java, TestNG");
        jobpage.enterMinSalary("400000");
        jobpage.enterMaxSalary("700000");
        jobpage.selectCurrency("INR (₹)");
        jobpage.enterBenefits("Health insurance");
        jobpage.selectInterviewRounds("3 Rounds");
    }

    @And("User selects application deadline")
    public void user_selects_application_deadline() throws InterruptedException {
        jobpage.selectApplicationDeadline();
    }

    @And("User selects interview rounds")
    public void user_selects_interview_rounds() throws InterruptedException {
        jobpage.selectInterviewRounds("3 Rounds");
    }

    @And("User clicks Create Job")
    public void user_clicks_create_job()  {
        jobpage.clickCreateJob();
    }

    @Then("Job should be created successfully")
    public void job_should_be_created_successfully()throws InterruptedException {
        System.out.println("Job created successfully");

    }
}