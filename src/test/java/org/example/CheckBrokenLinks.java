package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class CheckBrokenLinks {

    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.brokenlinkcheck.com/");
        List<WebElement> links = driver.findElements(By.xpath("//a"));
        int noOfLinks = links.size();
        System.out.println(noOfLinks);
        int count =1;
        for (WebElement e : links) {
            String url = e.getAttribute("href");

            if (url==null||url.isEmpty()) {
                System.out.println(count+" - "+"Empty or null link");
                count++;
                continue;
            }

           try {
                URL urlName = new URL(url);
                HttpURLConnection connection = (HttpURLConnection) urlName.openConnection();
                {
                    connection.connect();
                    int res = connection.getResponseCode();
                    if (res > 200) {
                        System.out.println(count+" - "+"Broken link: " + url + " | Response code: " + connection);
                        count++;
                    } else {
                        System.out.println(count+" - "+"Valid link: " + url+" | Response Msg:"+connection.getResponseMessage()+" |Response code: "+res);
                        count++;
                    }

                }

            }
            catch (IOException e1)
            {
                System.out.println("Exception for link: " + url + " | " + e1.getMessage());
            }

        }
        driver.quit();

    }
}
