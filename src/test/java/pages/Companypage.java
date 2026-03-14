package pages;

import drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Companypage {
    WebDriver driver;
    WebDriverWait wait;

    public Companypage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By companies     = By.xpath("//a[contains(@href,'companies')]");
    By addCompany    = By.xpath("//button[contains(text(),'Add Company')]");
    By companyName   = By.xpath("//input[@placeholder='e.g. TechCorp Inc.']");
    By companySize = By.xpath("//button[@role='combobox'][.//span[text()='Select company size']]");
    By companyAddress= By.xpath("//input[@placeholder='e.g. 123 Main Street, Suite 100']");
    By City          = By.xpath("//input[@placeholder='e.g. San Francisco']");
    By State         = By.xpath("//input[@id='create-state']");
    By zipCode       = By.xpath("//input[@id='create-zipcode']");
    By Country       = By.xpath("//input[@id='create-country']");
    By Website       = By.xpath("//input[@id='create-website']");
    By foundedYear   = By.xpath("//input[@id='create-founded']");
    By description   = By.xpath("//textarea[@id='create-description']");
    By addCompanyBtn = By.xpath("(//button[contains(text(),'Add Company')])[2]");

    // Click Companies menu
    public void clickCompanies() {
        wait.until(ExpectedConditions.elementToBeClickable(companies)).click();
    }

    // Click Add Company button (opens form)
    public void clickAddCompany() {
        wait.until(ExpectedConditions.elementToBeClickable(addCompany)).click();
    }

    // Enter Company Name
    public void enterCompanyName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(companyName)).sendKeys(name);
    }

// Click Company Size dropdown and select option
public void selectCompanySize(String size) {
    WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(companySize));
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", dropdown);
    By sizeOption = By.xpath("//div[normalize-space()='" + size + "']");
    wait.until(ExpectedConditions.elementToBeClickable(sizeOption)).click();
}
    // Enter Company Address
    public void enterCompanyAddress(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(companyAddress)).sendKeys(address);
    }

    // Enter City
    public void enterCity(String city) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(City)).sendKeys(city);
    }

    // Enter State
    public void enterState(String state) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(State)).sendKeys(state);
    }

    // Enter Zip Code
    public void enterZipCode(String zip) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCode)).sendKeys(zip);
    }

    // Enter Country
    public void enterCountry(String country) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Country)).sendKeys(country);
    }

    // Enter Website
    public void enterWebsite(String site) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Website)).sendKeys(site);
    }

    // Enter Founded Year
    public void enterFoundedYear(String year) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(foundedYear)).sendKeys(year);
    }

    // Enter Description
    public void enterDescription(String desc) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(description)).sendKeys(desc);
    }

    // Click Add Company button (submit form)
    public void clickAddCompanyButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addCompanyBtn)).click();
    }
}