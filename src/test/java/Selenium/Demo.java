package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
 WebDriver driver = new ChromeDriver();

 public void getUrl() throws InterruptedException {
     driver.get("https://www.facebook.com");
     Thread.sleep(4000);
     driver.quit();
 }
     public static void main (String[]args)throws InterruptedException {
     Demo demo = new Demo();
     demo.getUrl();
 }
}
