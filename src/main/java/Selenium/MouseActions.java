package Selenium;

import Common.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class MouseActions extends Utilities {
    WebDriver driver = browserLaunch();
    Actions acts = new Actions(driver);

    public void keyandMouseActions() throws InterruptedException {
        launchUrl("https://www.amazon.in/");
        windowMaximize();
        setImplicitTime(10);
        Thread.sleep(5000);


        WebElement hover = findElement(By.id("nav-link-accountList"));
        acts.moveToElement(hover).perform();

        WebElement Wishlist = findElement(By.xpath(" //span[text()=\"Baby Wishlist\"]"));
        Wishlist.click();

        WebElement Bottom = findElement(By.xpath("//span[contains(text(),'India')]/ancestor::a"));
        acts.scrollToElement(Bottom).perform();
        Bottom.click();
        Thread.sleep(7000);

        String current = driver.getCurrentUrl();
        if (current.contains("ListFlyout")) {
            System.out.println("Success");
        } else {
            System.out.println("Wrong page");
        }
        quitBrowser();
    }

    public void morekeys(){
       launchUrl("https://testautomationpractice.blogspot.com/");
       windowMaximize();
       setImplicitTime(15);
       WebElement element=findElement(By.xpath("//button[@ondblclick = 'myFunction1()']"));
       WebElement ele2 = findElement(By.cssSelector("#field2"));
       acts.scrollToElement(element).doubleClick().build().perform();
       ele2.sendKeys("Hello");
       System.out.println("Action Performed");

       WebElement source = findElement(By.id("draggable"));
       WebElement target = findElement(By.id("droppable"));
        acts.dragAndDrop(source,target).build().perform();

        // SLIDER

        WebElement minSlider = findElement(By.xpath("//div[@id='slider-range']//span[1]"));
        WebElement maxSlider = findElement(By.xpath("//div[@id='slider-range']//span[2]"));
        acts.scrollToElement(minSlider).perform();
        acts.clickAndHold(minSlider).moveByOffset(100, 0).release().perform();
        acts.clickAndHold(maxSlider).moveByOffset(-100, 0).release().perform();

    }
    public static void main(String[] args)throws InterruptedException {
        MouseActions ma = new MouseActions();
        //ma.keyandMouseActions();
        ma.morekeys();
    }
}