package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Dashboard {

    WebDriver driver;

    public Dashboard(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyDashboard() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Dashboard')]")
        ));

        System.out.println("Dashboard displayed successfully");
    }
}