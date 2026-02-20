package Selenium;

import Common.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class Locators extends Utilities {
    WebDriver driver = browserLaunch();

    public void sample() {
        launchUrl("https://www.letskodeit.com/practice");
        windowMaximize();
        setImplicitTime(15);

        WebElement sign = findElement(By.cssSelector("a.dynamic-link"));
        sign.click();

        WebElement email = findElement(By.cssSelector("#email"));
        type_values("ahamedbuhari1993@gmail.com", email);

        WebElement pass = findElement(By.cssSelector("input[placeholder='Password']"));
        type_values("Ahamed93", pass);

        WebElement login = findElement(By.cssSelector("#login"));
        login.click();
        quitBrowser();
    }
    public static void main(String[] args) {
        Locators obj = new Locators();
        obj.sample();
    }

}