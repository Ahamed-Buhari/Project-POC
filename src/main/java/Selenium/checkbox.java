package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class checkbox {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        // 1.select specific checkbox
        driver.findElement(By.xpath("//input[@id='sunday']")).click();

        //2 .select all checkkboxes

        List<WebElement> checkboxes= driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

        //using for loop
       /* for(int i=0;i< checkboxes.size();i++){
            checkboxes.get(i).click();
        }*/

        //using enhanced for loop
        for(WebElement checkbox:checkboxes)
        {
            checkbox.click();
        }


    }



}
