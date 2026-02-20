package Selenium;

import Common.Utilities;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class Screenshots extends Utilities {

    WebDriver driver = browserLaunch();

    public void getScreenshot() throws IOException{
        launchUrl("https://www.facebook.com/");
        setImplicitTime(15);
        windowMaximize();

       WebElement facebook=  findElement(By.partialLinkText("Forgotten password"));
       facebook.click();
       setImplicitTime(15);

       double b = 12345.783648;
       int a = (int)b;

        TakesScreenshot ts = (TakesScreenshot) driver;
         File src = ts.getScreenshotAs(OutputType.FILE);
         File des = new File("target/Screenshots/screen.png");
         FileHandler.copy(src,des);

          quitBrowser();

    }

      public static void main(String[] args) throws IOException {
        Screenshots sc = new Screenshots();
        sc.getScreenshot();
      }



}
