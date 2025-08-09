package org.example.EX01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Selenium02 {
    @Test
    public void test_selenium(){
        WebDriver driver=new ChromeDriver();
        driver=new EdgeDriver();
    }

}
