package Selenium;

import Common.Utilities;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Alerts extends Utilities {

    WebDriver driver = browserLaunch();

    public void handleAlert() {
        launchUrl("https://demo.automationtesting.in/Alerts.html");
        setImplicitTime(15);
        windowMaximize();

       // 1) Simple Alert (OK)
        WebElement alertClick = findElement(By.xpath("//button[@onclick='alertbox()']"));
        alertClick.click();
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

      // alertHandling
        Alert al = driver.switchTo().alert();
         al.accept();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

//2  Confirm Alert (OK & Cancel)
          WebElement yesNo= findElement(By.partialLinkText("Alert with OK &"));
          yesNo.click();

          WebElement conBox =findElement(By.xpath("//button[@onclick='confirmbox()']"));
          conBox.click();
          al.dismiss();


          WebElement text = findElement(By.linkText("Alert with Textbox"));
          text.click();

          WebElement promptBox = findElement(By.xpath("//button[@onclick='promptbox()']"));
          promptBox.click();

          al.sendKeys("Ahamed");
          al.accept();
    }

          public static void main(String[] args) {
          Alerts a = new Alerts();
          a.handleAlert();
    }
}
