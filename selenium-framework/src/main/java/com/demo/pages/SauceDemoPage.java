package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for Sauce Demo - Simple and clear for beginners
 */
public class SauceDemoPage {
    
    private WebDriver driver;
    
    // Constructor
    public SauceDemoPage(WebDriver driver) {
        this.driver = driver;
    }
    
    // ========== LOGIN PAGE ELEMENTS ==========
    
    // Username field
    public void enterUsername(String username) {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        usernameField.clear();
        usernameField.sendKeys(username);
        System.out.println("📝 Entered username: " + username);
    }
    
    // Password field
    public void enterPassword(String password) {
        WebElement passwordField = driver.findElement(By.id("password"));
        passwordField.clear();
        passwordField.sendKeys(password);
        System.out.println("🔑 Entered password");
    }
    
    // Login button
    public void clickLogin() {
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();
        System.out.println("🚀 Clicked login button");
    }
    
    // Full login method
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
    
    // ========== PRODUCT PAGE ELEMENTS ==========
    
    // Check if login successful (app logo appears)
    public boolean isLoginSuccessful() {
        try {
            WebElement logo = driver.findElement(By.className("app_logo"));
            return logo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    // Get product count
    public int getProductCount() {
        return driver.findElements(By.className("inventory_item")).size();
    }
    
    // Add first product to cart
    public void addFirstProductToCart() {
        WebElement firstProduct = driver.findElement(By.xpath("//button[contains(@id,'add-to-cart')]"));
        firstProduct.click();
        System.out.println("🛒 Added first product to cart");
    }
    
    // Add specific product to cart
    public void addProductToCart(String productName) {
        String xpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button";
        WebElement product = driver.findElement(By.xpath(xpath));
        product.click();
        System.out.println("🛒 Added product to cart: " + productName);
    }
    
    // Get cart badge count
    public String getCartCount() {
        try {
            WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
            return cartBadge.getText();
        } catch (Exception e) {
            return "0";
        }
    }
    
    // Click shopping cart
    public void clickShoppingCart() {
        WebElement cartLink = driver.findElement(By.className("shopping_cart_link"));
        cartLink.click();
        System.out.println("🛍️ Clicked shopping cart");
    }
    
    // ========== CART PAGE ELEMENTS ==========
    
    // Click checkout button
    public void clickCheckout() {
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();
        System.out.println("💳 Clicked checkout button");
    }
    
    // Fill checkout information
    public void fillCheckoutInfo(String firstName, String lastName, String postalCode) {
        // First name
        WebElement firstNameField = driver.findElement(By.id("first-name"));
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
        
        // Last name
        WebElement lastNameField = driver.findElement(By.id("last-name"));
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
        
        // Postal code
        WebElement postalCodeField = driver.findElement(By.id("postal-code"));
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
        
        System.out.println("📋 Filled checkout information");
    }
    
    // Click continue button
    public void clickContinue() {
        WebElement continueButton = driver.findElement(By.id("continue"));
        continueButton.click();
        System.out.println("➡️ Clicked continue button");
    }
    
    // Click finish button
    public void clickFinish() {
        WebElement finishButton = driver.findElement(By.id("finish"));
        finishButton.click();
        System.out.println("🏁 Clicked finish button");
    }
    
    // Get order completion message
    public String getCompletionMessage() {
        WebElement completeHeader = driver.findElement(By.className("complete-header"));
        return completeHeader.getText();
    }
    
    // ========== UTILITY METHODS ==========
    
    // Get page title
    public String getPageTitle() {
        return driver.getTitle();
    }
    
    // Check if element is displayed
    public boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    // Click element by locator
    public void clickElement(By locator) {
        driver.findElement(locator).click();
    }
    
    // Get text from element
    public String getElementText(By locator) {
        return driver.findElement(locator).getText();
    }
}
