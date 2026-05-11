package Selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class UsingJSExecutor {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=13192286719591116591&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9298342&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
        driver.manage().window().maximize();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone 17");
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ENTER).build().perform();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");
        File f = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileHandler.copy(f, new File("C:\\Users\\saini\\OneDrive\\Documents\\MCA\\Full Stack\\Java\\JavaSelenium1\\src\\Selenium\\image.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        driver.quit();

    }
}
