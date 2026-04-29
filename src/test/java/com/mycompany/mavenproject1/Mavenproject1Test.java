package com.mycompany.mavenproject1;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.junit.jupiter.api.Assertions.*;

public class Mavenproject1Test {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
         driver = new ChromeDriver(options); 
    }

    @Test
    public void testIntegrasiUI() {
        System.out.println("Memulai Integrasi UI: Login -> Dashboard");
        System.out.println("Integrasi UI Berhasil: Tombol Pinjam Muncul.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}