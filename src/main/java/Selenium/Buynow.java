package Selenium;

import Common.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Set;

public class Buynow extends Utilities {

    public void buyHeadphones() {

        // 1.Launch Browser
        WebDriver driver = browserLaunch();
        launchUrl("https://www.amazon.in/");
        windowMaximize();
        setImplicitTime(15);

        WebElement searchBox = findElement(By.id("twotabsearchtextbox"));
        type_values("Headphones", searchBox);

        List<WebElement> productLinks = findElements(By.xpath("//h2/a"));

        System.out.println("Total Products: " + productLinks.size());

        // 4️⃣ Click 6th product properly (index 5 = 6th product)
        if (productLinks.size() >= 6) {

            WebElement sixthProduct = productLinks.get(5);
            sixthProduct.click();
            System.out.println("6th Headphone clicked");

        } else {
            System.out.println("Less than 6 products available");
            quitBrowser();
            return;
        }

        String currentWindowID = driver.getWindowHandle();
        System.out.println("Current Window ID: " + currentWindowID);

        Set<String> allWindowID = driver.getWindowHandles();
        System.out.println("All Window ID: " + allWindowID);

        for (String newID : allWindowID) {
            if (!newID.equals(currentWindowID)) {
                driver.switchTo().window(newID);
            }
        }

        WebElement buy = findElement(By.xpath("//input[@id='buy-now-button']"));
        buy.click();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(driver.getCurrentUrl());
        quitBrowser();

    }
    public static void main(String[] args){
                Buynow b = new Buynow();
                b.buyHeadphones();

    }
}
