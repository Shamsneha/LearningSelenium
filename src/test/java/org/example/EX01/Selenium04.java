package org.example.EX01;

import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium04 {
    public static void main(String[] args){
        ChromeDriver driver= new ChromeDriver();
        driver.get("https:sdet.live");
        driver.quit();
    }
}
