package Selenium;
import POM.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestClass {

        @Test
        public void testLogin() {

            WebDriver driver = new ChromeDriver();
            driver.get("https://example.com/login");

            LoginPage login = new LoginPage(driver);

            login.enterUsername("testuser");
            login.enterPassword("password123");
            login.clickLogin();

            driver.quit();
        }
    }
