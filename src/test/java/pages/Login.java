package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Login {

    WebDriver driver;
    WebDriverWait wait;

    By email    = By.xpath("//input[@id='identifier']");
    By password = By.xpath("//input[@id='password']");
    By loginBtn = By.xpath("//button[normalize-space()='Log In']");

    public Login(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void enterEmail(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(value);
    }

    public void enterPassword(String value) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(value);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }
}