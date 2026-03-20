package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.sql.Driver;
import java.time.Duration;

public class DatePicker
{
    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
//        driver.get("https://seleniumpractise.blogspot.com/search?q=date");
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
     /*   driver.findElement(By.id("datepicker")).click();
        //        driver.findElements(By.xpath("//table[contains(@class,'datepicker')]//a"));
//        driver.findElement(By.xpath("//a[text()='20']")).click();


        while(true)
        {
            String ele = driver.findElement(By.xpath("//span[contains(@class,'datepicker-month')]")).getText();
            String ele2 = driver.findElement(By.xpath("//span[contains(@class,'datepicker-year')]")).getText();
            if (ele.equals("February") && ele2.equals("2027"))
            {
                driver.findElement(By.xpath("//a[text()='20']")).click();
                System.out.println("Date Selected"+" "+ele+" "+ele2);
                TakesScreenshot sc = (TakesScreenshot) driver;
                File fl = sc.getScreenshotAs(OutputType.FILE);
                File st = new File("./Screenshot/Screen"+System.currentTimeMillis()+".png");
                FileHandler.copy(fl,st);
                break;
            }
            else
            {
                System.out.println(ele+" "+ele2);
                driver.findElement(By.xpath("//span[text()='Next']")).click();
            }

        }*/

//        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.makemytrip.com/flights/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
        driver.findElement(By.xpath("//div[div[@class='tp-dt-header-icon']]/div[last()]")).click();
        driver.findElement(By.xpath("//label[@for='departure']")).click();

//        Actions act = new Actions(driver);
//        act.moveByOffset(0,0).click().perform();
//        System.out.println("off set done");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


        while(true) {
            System.out.println("Inside");
            WebElement ele = driver.findElement(By.xpath("//div[@class='DayPicker-Months']/div[last()]/div[@class='DayPicker-Caption']"));
            String monthName = ele.getText();
            System.out.println(monthName);
            if (monthName.equals("June 2026")) {

                System.out.println("Inside Month");
                WebElement selectDate = driver.findElement(By.xpath("//div[contains(@aria-label,'Jun')]//p[text()='15']"));
                System.out.println(selectDate.getText());
                selectDate.click();
                break;
            }
            else
            {
                driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
                System.out.println("Not able to find");
            }
        }


        try {
            driver.findElement(By.xpath("//div[@data-cy='returnArea']")).click();
        }
        catch (StaleElementReferenceException e)
        {
            WebElement  relocate =driver.findElement(By.xpath("//div[@data-cy='returnArea']"));
            relocate.click();
        }



        while(true) {
            System.out.println("Inside Second");
            WebElement ele = driver.findElement(By.xpath("//div[@class='DayPicker-Months']/div[last()]/div[@class='DayPicker-Caption']"));
            String monthName = ele.getText();
            System.out.println(monthName);
            if (monthName.contains("July")) {

                System.out.println("Inside Second Month");
                driver.findElement(By.xpath("//div[contains(@aria-label,'Jun')]//p[text()='20']")).click();
                break;
            }
            else
            {
                driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
                System.out.println("Not able to find Second ");
            }
        }
        driver.quit();


    }
}
