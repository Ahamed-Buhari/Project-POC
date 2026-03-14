package Selenium;

import Common.Utilities;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HandleAlerts extends Utilities {
    WebDriver driver = browserLaunch();
    public void Handles(){
        launchUrl("https://the-internet.herokuapp.com/javascript_alerts");
        setImplicitTime(5000);
        windowMaximize();

    //Normal alert with ok button
     /* WebElement OK= findElement(By.xpath("//button[@onclick='jsAlert()']"));
        OK.click();
        Alert myalert= driver.switchTo().alert();
        myalert.accept();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
            */

        //2 . Confirmation Alert (OK & Cancel)
       /* WebElement confirm = findElement(By.xpath("//button[@onclick='jsConfirm()']"));
        confirm.click();
        driver.switchTo().alert().dismiss();
        driver.switchTo().alert().accept(); */


        //3 promopt

        WebElement prompt= findElement(By.xpath("//button[@onclick='jsPrompt()']"));
        prompt.click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Alert Myprompt= driver.switchTo().alert();
       Myprompt.sendKeys("Ahamed");
       Myprompt.accept();





    }


       public static void main(String[] args){
        HandleAlerts a = new HandleAlerts ();
        a.Handles();
       }





}
