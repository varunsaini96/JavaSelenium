package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestNG_Project {

    ChromeDriver driver = new ChromeDriver();

    @Test(priority = 1)
    void OpenWebPage(){
        driver.get("http://automationexercise.com");
        driver.manage().window().maximize();
    }

    @Test(priority = 2)
    void ViewProduct(){
        driver.findElement(By.xpath("//a[@href='/product_details/3']")).click();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Test(priority = 3)
    void IncreaseQuantity(){
        WebElement input = driver.findElement(By.id("quantity"));
        input.clear();
        input.sendKeys("4");
    }

    @Test(priority = 4)
    void ProductDisplay() {
        driver.findElement(By.xpath("//button[@class='btn btn-default cart']")).click();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Test(priority = 5)
    void ViewCart(){
        driver.findElement(By.xpath("//u[contains(text(),'View Cart')]")).click();

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.quit();
    }

}
