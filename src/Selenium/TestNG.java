package Selenium;

import org.testng.annotations.Test;

public class TestNG {

    @Test(priority = 1)
    void OpenWebPage(){
        System.out.println("Hello");
    }

    @Test(priority = 2)
    void EnterField(){
        System.out.println("Hello is printing on second priority");
    }
}
