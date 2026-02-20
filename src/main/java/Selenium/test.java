package Selenium;

import Common.Utilities;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class test extends Utilities {
    WebDriver driver = browserLaunch();

    public void actiontest(){
        Actions act = new Actions(driver);
        launchUrl("https://www.automationtesting.co.uk/index.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        WebElement actbutton = findElement(By.xpath("//a[text()='Actions']"));
        actbutton.click();

        WebElement dragFrom = findElement(By.id("dragtarget"));
        //WebElement dragTo = findElement(By.xpath("(//div[@class='droptarget'])[1]"));
        WebElement dragTo = findElement(By.cssSelector(".droptarget"));
        act.clickAndHold(dragFrom).moveToElement(dragTo).build().perform();

        WebElement hold = findElement(By.xpath("//*[@id=\"click-box\"]"));
        act.clickAndHold(hold).pause(Duration.ofSeconds(2)).release().perform();

        WebElement doubleClick = findElement(By.xpath("//*[@id=\"doubClickStartText\"]"));
        act.doubleClick(doubleClick).perform();

        WebElement holdShiftClick = findElement(By.xpath("//p[text()='Hold Shift & Click Here']"));
        act.keyDown(Keys.SHIFT).click(holdShiftClick).keyUp(Keys.SHIFT).build().perform();

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String actualText = alert.getText();
        String expectedText = "The SHIFT key was pressed!";
        if (actualText.equals(expectedText)){
            System.out.println("Test Successful");
            alert.accept();
        }else {
            System.out.println("Test Unsuccessful");
        }


    }


    public void loginTest() {

        WebDriver driver = browserLaunch();  // initialize browser
        launchUrl("https://automationtesting.co.uk/loginPortal.html");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // User Name
        WebElement username = findElement(By.id("login_text"));
        username.sendKeys("test");
        // Password
        WebElement password = findElement(By.id("login_password"));
        password.sendKeys("test123");
         // Login
        WebElement loginBtn = findElement(By.id("login_btn"));
        loginBtn.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String text = alert.getText();
        System.out.println("Actual Alert Text: " + text);
        String expectedText = "validation succeeded";

        if (text.equals(expectedText)) {
            System.out.println("Test Pass");
        } else {
            System.out.println("Test Fail");
        }

        alert.accept();

        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        quitBrowser();
    }
    public static void main(String[] args) {
        test t = new test();
       // t.actiontest();
        t.loginTest();
    }
}
