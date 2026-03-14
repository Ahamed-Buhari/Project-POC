package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    WebDriver driver;
    WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void click(By element){
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void type(By element, String text){
        wait.until(ExpectedConditions.visibilityOfElementLocated(element)).sendKeys(text);
    }

    public void clearAndType(By element, String text){
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(element));
        el.clear();
        el.sendKeys(text);
    }

    public void jsClick(By element){
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(element));
        ((JavascriptExecutor)driver).executeScript("arguments[0].click();", el);
    }

    public void selectDropdown(By dropdown, String value){
        jsClick(dropdown);
        By option = By.xpath("//*[contains(text(),'"+value+"')]");
        jsClick(option);
    }

    public void scrollTo(By element){
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(element));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", el);
    }
}
