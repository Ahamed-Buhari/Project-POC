package Selenium;

import Common.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Selects extends Utilities {

    WebDriver driver = browserLaunch();

    public void selectOption(){
        launchUrl("https://www.automationtesting.co.uk/dropdown.html");
        windowMaximize();
        setImplicitTime(15);

        WebElement drop = findElement(By.cssSelector("#cars"));
        Select sl = new Select(drop);
       // sl.selectByVisibleText("Honda"); // text
       // sl.selectByValue("jeep");   // value
        sl.selectByIndex(5);  // index

        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        quitBrowser();
    }

   public static void main(String[] args){
        Selects s = new Selects();
        s.selectOption();

   }



}
