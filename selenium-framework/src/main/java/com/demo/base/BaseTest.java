package com.demo.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Base Test Class - Simple setup for beginners
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Properties config;
    
    /**
     * Setup method - runs before each test
     */
    @BeforeMethod
    public void setUp() {
        // Load configuration
        loadConfig();
        
        // Setup WebDriver
        setupWebDriver();
        
        // Navigate to website
        driver.get(config.getProperty("website.url"));
        
        System.out.println("✅ Browser opened and navigated to: " + config.getProperty("website.url"));
    }
    
    /**
     * Cleanup method - runs after each test
     */
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            System.out.println("❌ Test Failed: " + result.getName());
        } else {
            System.out.println("✅ Test Passed: " + result.getName());
        }
        
        // Close browser
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Load configuration from properties file
     */
    private void loadConfig() {
        try {
            config = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            config.load(fis);
            fis.close();
        } catch (IOException e) {
            System.out.println("❌ Error loading config file: " + e.getMessage());
        }
    }
    
    /**
     * Setup WebDriver with Chrome
     */
    private void setupWebDriver() {
        // Setup Chrome driver automatically
        WebDriverManager.chromedriver().setup();
        
        // Create Chrome driver instance
        driver = new ChromeDriver();
        
        // Maximize window
        driver.manage().window().maximize();
        
        // Setup wait
        int explicitWait = Integer.parseInt(config.getProperty("explicit.wait", "30"));
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
        
        // Set implicit wait
        int implicitWait = Integer.parseInt(config.getProperty("implicit.wait", "10"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
    }
    
    /**
     * Helper method to wait for few seconds
     */
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
