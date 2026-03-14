package Selenium;

import Common.Utilities;
import org.openqa.selenium.WebDriver;

public class Selectdropdown extends Utilities {
        WebDriver driver = browserLaunch();
        public void drop(){
            launchUrl("https://https://testautomationpractice.blogspot.com/");
            setImplicitTime(5000);
            windowMaximize();
        }

   public static void main(String[] args) {
       Selectdropdown sd = new Selectdropdown();
       sd.drop();
   }
}

