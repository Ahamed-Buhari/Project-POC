package Selenium;

import Common.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class washing extends Utilities {

    WebDriver driver = browserLaunch();

    public void WashSelect() {
        launchUrl("https://www.flipkart.com/");
        setImplicitTime(15);
        windowMaximize();

        WebElement Search = findElement(By.xpath("//input[contains(@placeholder,'Search')]"));
        type_values("Washing Machine", Search);

        List<WebElement> WashingMachine = findElements(By.xpath("//div[@class='ZFwe0M row']"));
        System.out.println(WashingMachine.size());

        WebElement five = WashingMachine.get(5);
        if (five.isDisplayed()) {
            five.click();
            System.out.println("Washing Machine is  clicked");
        } else {
            System.out.println("Washing Machine  is not shown");
        }
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        quitBrowser();
    }
    public static void main(String[] args){
        washing w = new washing();
        w.WashSelect();
    }
}
