package Selenium;

import Common.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Set;

public class elements extends Utilities {
    WebDriver driver = browserLaunch();

    public void AirpodsSelect(String Airpods){
        launchUrl("https://www.flipkart.com/");
        windowMaximize();
        setImplicitTime(15);

        WebElement Searchbox= findElement(By.xpath("//input[contains(@placeholder,'Search for Products')]"));
        type_values(Airpods, Searchbox);

        List<WebElement> AirpodsList = findElements(By.xpath("//div[@class='RGLWAk']"));
        System.out.println(AirpodsList.size());

        WebElement ten = AirpodsList.get(10);
        if(ten.isDisplayed()){
            ten.click();
            System.out.println("Airpods is  clicked");
        }else {
            System.out.println("Airpods is not shown");
        }

        String currentWindowID = driver.getWindowHandle();
        System.out.println("Current Window ID: " + currentWindowID);

        Set<String> allWindowID = driver.getWindowHandles();
        System.out.println("All Window ID: " + allWindowID);

        for(String newID : allWindowID){
            if(!newID.equals(currentWindowID)){
                driver.switchTo().window(newID);
            }
        }

        WebElement buy = findElement(By.xpath("//div[text()='Buy now']"));
        buy.click();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        quitBrowser();
    }
    public static void main(String[] args){
      elements e = new elements();
      e.AirpodsSelect("Airpods");
    }
}
