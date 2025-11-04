package com.mousumi.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementEx {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.facebook.com/");
	WebElement email = driver.findElement(By.id("email"));
	email.sendKeys("mou1999thewind@gmail.com");
	driver.navigate().refresh();
	email.sendKeys("anbb@gmail.com");

    // Step 5: Just wait so you can see the result before quitting
    Thread.sleep(3000);
    driver.quit();
}
}
