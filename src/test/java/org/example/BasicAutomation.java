package org.example;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class BasicAutomation {

    public static void main(String[] agrs) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://freelance-learn-automation.vercel.app/login");

//        Thread.sleep(3000);
        driver.findElement(By.linkText("New user? Signup")).click();
        Thread.sleep(3000);
        driver.manage().window().maximize();
        driver.findElement(By.id("name")).sendKeys("tamil");
        driver.findElement(By.id("email")).sendKeys("tetss22j22@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Test@44426");
        List<WebElement> selectcheckbox = driver.findElements(By.className("form-check-input"));
        selectcheckbox.get(1).click();
        Select country = new Select(driver.findElement(By.name("state")));
        country.selectByValue("Assam");
        country.selectByIndex(5);
        List<WebElement> selectgender = driver.findElements(By.className("gender"));
        selectgender.get(1).click();
        Thread.sleep(5000);
        Select hobby = new Select(driver.findElement(By.id("hobbies")));
        hobby.selectByVisibleText("Playing");
        hobby.selectByVisibleText("Reading");
        System.out.println(hobby.getAllSelectedOptions());
        WebElement submitbutton = driver.findElement(By.className("submit-btn"));
        if (submitbutton.isEnabled()) {
            submitbutton.click();
        } else {
            System.out.println("Failed");
        }

}}
