package Selenium;

import Common.Utilities;
import org.openqa.selenium.*;

import java.time.Duration;

public class Amazon  extends Utilities {

    WebDriver driver = browserLaunch();

    public void Search() throws InterruptedException {
        launchUrl("https://www.amazon.in/");
        //launchUrl("https://www.flipkart.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
        search.sendKeys("Mobiles", Keys.ENTER);

        WebElement results = findElement(By.xpath("//h2[text()='Results']"));

        if (results.isDisplayed()) {
            System.out.println("Search is Successful");
        } else {
            System.out.println("Search is Not Successful");
        }

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Brand
        WebElement brand = findElement(By.xpath("//span[text()='Brands']"));


        js.executeScript("arguments[0].scrollIntoView(true);", brand);

        if (brand.isDisplayed()) {
            System.out.println("Brand is displayed");
        } else {
            System.out.println("Brand is not displayed");
        }


        // RAM Size
        WebElement ram = findElement(By.xpath("//span[text()='RAM Size']"));
        js.executeScript("arguments[0].scrollIntoView(true);", ram);

        if (ram.isDisplayed()) {
            System.out.println("RAM Size is displayed");
        } else {
            System.out.println("RAM Size is not displayed");
        }

        // Storage Capacity
        WebElement storage = findElement(By.xpath("//span[text()='Storage Capacity']"));
        js.executeScript("arguments[0].scrollIntoView(true);", storage);
        if (storage.isDisplayed()) {
            System.out.println("Storage Capacity  is displayed");
        } else {
            System.out.println("Storage Capacity is not displayed");
        }

        // Battery Capacity
        WebElement battery = findElement(By.xpath("//span[text()='Battery Capacity']"));
        //js.executeScript("arguments[0].scrollIntoView(true);", battery);
        if (battery.isDisplayed()) {
            System.out.println("Battery Capacity filter is displayed");
        } else {
            System.out.println("Battery Capacity is not displayed");
        }

    }

    public void amazonFinds() {
        launchUrl("https://www.amazon.in/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
        search.sendKeys("Mobiles", Keys.ENTER);

        // See more Method
        WebElement seeMore = findElement(By.xpath("//span[text()='Brands']/parent::div/following-sibling::ul//span[text()='See more']"));
        if (seeMore.isDisplayed()) {
            System.out.println("See more is displayed");
            seeMore.click();
        } else {
            System.out.println("See more is NOT displayed");
        }

        // brand method
        WebElement vivo = findElement(By.xpath("//span[text()='Brands']/parent::div/following-sibling::ul//span[text()='vivo']"));
        if (vivo.isDisplayed()) {
            System.out.println("Vivo brand is displayed");
            vivo.click();
        } else {
            System.out.println("Vivo brand is NOT displayed");
        }
    }

       // Operating System
       public void selectOperatingSystem() {
           launchUrl("https://www.amazon.in/");
           driver.manage().window().maximize();
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
           WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
           search.sendKeys("Mobiles", Keys.ENTER);
           WebElement osSeemore = findElement(By.xpath("//span[text()= 'Operating System']/parent::div/following-sibling::ul//span[text()='See more']"));

           if (osSeemore.isDisplayed()) {
               System.out.println("OS See more is displayed");
               osSeemore.click();
           } else {
               System.out.println("OS See more is NOT displayed");
           }

           // Android options
           WebElement android = findElement(By.xpath("//span[text()='Operating System']/parent::div/following-sibling::ul//span[text()='Android 14']"));
           if (android.isDisplayed()) {
               System.out.println("Android OS is displayed");
               android.click();
           } else {
               System.out.println("Android OS is NOT displayed");
           }
       }



    // Resolution - See more

    public void selectDisplayResolution() {
        WebElement resSeeMore = findElement(By.xpath("//span[text()='Display Resolution']/parent::div/following-sibling::ul//span[text()='See more']"));
        if (resSeeMore.isDisplayed()) {
            System.out.println("Resolution See more is displayed");
            resSeeMore.click();
        } else {
            System.out.println("Resolution See more is NOT displayed");
        }


        // Resolution option
       // WebElement resolution = findElement(By.xpath("//span[text()='Display Resolution']/



    }


    public static void main(String[] args) throws InterruptedException {
        Amazon amazon = new Amazon();
       // amazon.Search();
       // amazon.amazonFinds();
        amazon.selectOperatingSystem();
        Thread.sleep(8000);
        amazon.quitBrowser();
    }


}