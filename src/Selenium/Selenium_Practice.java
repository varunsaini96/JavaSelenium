package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selenium_Practice {
    public static void main(String[] args){
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        driver.manage().window().maximize();
        try {
            Thread.sleep(2000);
        } catch (Exception e){};
        driver.findElement(By.id("my-text-id")).sendKeys("Varun Saini");
        driver.findElement(By.name("my-password")).sendKeys("Varun@123");
        driver.findElement(By.name("my-textarea")).sendKeys("I am good developer");
        driver.findElement(By.xpath("//a[@href='./index.html']")).click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.navigate().back();
        Select select = new Select(driver.findElement(By.name("my-select")));
        select.selectByVisibleText("Three");
        driver.findElement(By.id("my-check-1")).click();
        driver.findElement(By.id("my-check-2")).click();
//        driver.findElement(By.xpath("//button[@class = 'btn btn-outline-primary mt-3']")).click();
        //or
        driver.findElement(By.xpath("//button[contains(text(), 'Submit')]")).click();
        driver.quit();
    }
}
