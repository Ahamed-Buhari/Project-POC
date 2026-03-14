package Common;

import drivers.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Utilities {

    public WebDriverWait getWait(){
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(20));
    }

    public WebElement wait_for_element_visible(By locator){
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }



    public void windowMaximize() {
        DriverManager.getDriver().manage().window().maximize();
    }

    public void setImplicitTime(long time) {
        DriverManager.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
    }

    public void type_values(String value, By locator){
        wait_for_element_visible(locator).sendKeys(value);

    }

    public void launchUrl(String url) {
        DriverManager.getDriver().get(url);
    }

    public void quitBrowser() {
        DriverManager.getDriver().quit();
    }


    public WebElement wait_for_element_visible(WebElement element) {
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    public List<WebElement> wait_for_elements_visible(By locator) {
        return getWait().until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    public List<WebElement> wait_for_elements_visible(List<WebElement> elements) {
        return getWait().until(ExpectedConditions.visibilityOfAllElements(elements));
    }

    public WebElement wait_for_element_clickable(By locator){
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }


    public WebElement wait_for_element_clickable(WebElement element) {
        return getWait().until(ExpectedConditions.elementToBeClickable(element));
    }


    public Alert wait_for_alert(){
        return getWait().until(ExpectedConditions.alertIsPresent());
    }

    public WebElement wait_for_element_presence(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }


    public WebElement wait_for_element_presence(WebElement element) {
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    public void click_element(By locator) {
        wait_for_element_clickable(locator).click();
    }

}



