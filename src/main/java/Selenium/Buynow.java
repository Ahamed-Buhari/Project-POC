package Selenium;

import Common.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Buynow extends Utilities {

    public void buyHeadphones() {

        // 1.Launch Browser
        WebDriver driver = browserLaunch();
        launchUrl("https://www.amazon.in/");
        windowMaximize();
        setImplicitTime(15);

        WebElement searchBox = findElement(By.id("twotabsearchtextbox"));
        type_values("Headphones", searchBox);




        public static void main(String[] args){
                Buynow b = new Buynow();
                b.buyHeadphones();

    }
}
