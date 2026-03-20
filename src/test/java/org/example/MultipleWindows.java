package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.List;
import java.util.Set;

public class MultipleWindows {

    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testgrid.io/blog/window-handling-in-selenium/#");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        List<WebElement> pages = driver.findElements(By.xpath("//div[@class='llm-sharing-wrapper']//a"));

        String parent = driver.getWindowHandle();

        for(int i=0;i<pages.size();i++)
        {
            WebElement ele = driver.findElements(By.xpath("//div[@class='llm-sharing-wrapper']//a")).get(i);
            ele.click();

            Set<String> allPages = driver.getWindowHandles();
            for(String child: allPages)
            {
                if(!child.equals(parent))
                {
                    driver.switchTo().window(child);
                    break;
                }
            }

            String title  = driver.getTitle();
            if(title!=null && title.toLowerCase().contains("perplexity"))
            {
                System.out.println("Reached targeted child");
                driver.findElement(By.xpath("//div[@id='ask-input']")).sendKeys("Hi Welcome");
                System.out.println("Reached targeted child and types");
                driver.close();
                driver.switchTo().window(parent);
                driver.quit();
                break;
            }

            driver.close();
            driver.switchTo().window(parent);
        }

    }
}
