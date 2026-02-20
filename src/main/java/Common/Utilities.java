package Common;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Utilities {
    public WebDriver driver;
    WebDriverWait wait;

    public WebDriver browserLaunch(){
        driver = new ChromeDriver();
        return driver;
    }

    public void windowMaximize(){
        driver.manage().window().maximize();
    }

    public void setImplicitTime(long time){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
    }

    public void type_values(String value,WebElement element){
        element.sendKeys(value);
        element.sendKeys(Keys.ENTER);
    }

    public void launchUrl(String url){
        driver.get(url);
    }

    public void quitBrowser(){
        driver.quit();
    }

    public WebElement findElement(By locator) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element;

    }
        public List<WebElement> findElements (By locator){
            wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            return elements;
        }
    }




