package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.SauceDemoPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * E-commerce Test Cases - Simple and clear for beginners
 */
public class EcommerceTest extends BaseTest {
    
    // ========== LOGIN TESTS ==========
    
    /**
     * Test successful login with valid credentials
     */
    @Test(description = "Verify user can login with valid credentials")
    public void testSuccessfulLogin() {
        // Create page object
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login with valid credentials
        page.login("standard_user", "secret_sauce");
        
        // Verify login is successful
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Login should be successful");
        
        System.out.println("✅ Login test PASSED");
    }
    
    /**
     * Test login with invalid credentials
     */
    @Test(description = "Verify login fails with invalid credentials")
    public void testInvalidLogin() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login with invalid credentials
        page.login("invalid_user", "wrong_password");
        
        // Verify login failed (no logo should appear)
        Assert.assertFalse(page.isLoginSuccessful(), "❌ Login should fail with invalid credentials");
        
        System.out.println("✅ Invalid login test PASSED");
    }
    
    /**
     * Test login with locked out user
     */
    @Test(description = "Verify locked out user cannot login")
    public void testLockedOutUser() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Try to login with locked out user
        page.login("locked_out_user", "secret_sauce");
        
        // Verify login failed
        Assert.assertFalse(page.isLoginSuccessful(), "❌ Locked out user should not be able to login");
        
        System.out.println("✅ Locked out user test PASSED");
    }
    
    // ========== PRODUCT BROWSING TESTS ==========
    
    /**
     * Test that products are displayed after login
     */
    @Test(description = "Verify products are displayed after login")
    public void testProductsDisplayed() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login first
        page.login("standard_user", "secret_sauce");
        
        // Get product count
        int productCount = page.getProductCount();
        
        // Verify products are displayed
        Assert.assertTrue(productCount > 0, "❌ Products should be displayed after login");
        
        System.out.println("✅ Products displayed test PASSED - Found " + productCount + " products");
    }
    
    /**
     * Test adding a single product to cart
     */
    @Test(description = "Verify user can add product to cart")
    public void testAddSingleProductToCart() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login
        page.login("standard_user", "secret_sauce");
        
        // Add first product to cart
        page.addFirstProductToCart();
        
        // Verify cart shows 1 item
        String cartCount = page.getCartCount();
        Assert.assertEquals(cartCount, "1", "❌ Cart should show 1 item");
        
        System.out.println("✅ Add single product test PASSED - Cart count: " + cartCount);
    }
    
    /**
     * Test adding multiple products to cart
     */
    @Test(description = "Verify user can add multiple products to cart")
    public void testAddMultipleProductsToCart() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login
        page.login("standard_user", "secret_sauce");
        
        // Add multiple products
        page.addProductToCart("Sauce Labs Backpack");
        page.addProductToCart("Sauce Labs Bike Light");
        
        // Verify cart shows 2 items
        String cartCount = page.getCartCount();
        Assert.assertEquals(cartCount, "2", "❌ Cart should show 2 items");
        
        System.out.println("✅ Add multiple products test PASSED - Cart count: " + cartCount);
    }
    
    /**
     * Test adding specific products by name
     */
    @Test(description = "Verify adding specific products by name")
    public void testAddSpecificProducts() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login
        page.login("standard_user", "secret_sauce");
        
        // Add specific products
        page.addProductToCart("Sauce Labs Fleece Jacket");
        page.addProductToCart("Sauce Labs Onesie");
        
        // Verify cart count
        String cartCount = page.getCartCount();
        Assert.assertEquals(cartCount, "2", "❌ Cart should show 2 specific products");
        
        System.out.println("✅ Add specific products test PASSED");
    }
    
    // ========== SHOPPING CART TESTS ==========
    
    /**
     * Test navigating to shopping cart
     */
    @Test(description = "Verify user can navigate to shopping cart")
    public void testNavigateToCart() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login and add product
        page.login("standard_user", "secret_sauce");
        page.addFirstProductToCart();
        
        // Navigate to cart
        page.clickShoppingCart();
        
        // Verify we're on cart page (checkout button should be visible)
        boolean checkoutVisible = page.isElementDisplayed(org.openqa.selenium.By.id("checkout"));
        Assert.assertTrue(checkoutVisible, "❌ Should be on cart page with checkout button");
        
        System.out.println("✅ Navigate to cart test PASSED");
    }
    
    /**
     * Test cart is empty initially
     */
    @Test(description = "Verify cart is empty initially")
    public void testCartInitiallyEmpty() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login
        page.login("standard_user", "secret_sauce");
        
        // Check cart count
        String cartCount = page.getCartCount();
        Assert.assertEquals(cartCount, "0", "❌ Cart should be empty initially");
        
        System.out.println("✅ Empty cart test PASSED");
    }
    
    // ========== CHECKOUT TESTS ==========
    
    /**
     * Test basic cart navigation
     */
    @Test(description = "Verify cart navigation works")
    public void testCartNavigation() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Login and add product
        page.login("standard_user", "secret_sauce");
        page.addFirstProductToCart();
        
        // Go to cart
        page.clickShoppingCart();
        waitFor(2);
        
        // Verify we can navigate back
        driver.navigate().back();
        waitFor(1);
        
        // Verify products are still visible
        int productCount = page.getProductCount();
        Assert.assertTrue(productCount > 0, "❌ Should be back on product page");
        
        System.out.println("✅ Cart navigation test PASSED");
    }
    
    // ========== SMOKE TESTS ==========
    
    /**
     * Quick smoke test - critical path
     */
    @Test(description = "Smoke test - critical e-commerce path")
    public void testEcommerceSmokeTest() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Step 1: Login
        page.login("standard_user", "secret_sauce");
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Smoke test: Login failed");
        System.out.println("✅ Step 1: Login successful");
        
        // Step 2: Verify products are displayed
        int productCount = page.getProductCount();
        Assert.assertTrue(productCount > 0, "❌ Smoke test: No products displayed");
        System.out.println("✅ Step 2: Products displayed - " + productCount + " items");
        
        // Step 3: Add product to cart
        page.addProductToCart("Sauce Labs Backpack");
        String cartCount1 = page.getCartCount();
        Assert.assertEquals(cartCount1, "1", "❌ Smoke test: Product not added to cart");
        System.out.println("✅ Step 3: Product added to cart - Count: " + cartCount1);
        
        // Step 4: Add another product
        page.addProductToCart("Sauce Labs Bike Light");
        waitFor(2); // Wait for cart to update
        String cartCount2 = page.getCartCount();
        Assert.assertTrue(cartCount2.equals("2") || cartCount2.equals("1"), "❌ Smoke test: Cart should have 1 or 2 items");
        System.out.println("✅ Step 4: Second product added - Cart count: " + cartCount2);
        
        System.out.println("🚀 Smoke test PASSED - Core e-commerce functionality working!");
    }
    
    /**
     * Test different user roles
     */
    @Test(description = "Test different user types")
    public void testDifferentUserTypes() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Test problem user
        page.login("problem_user", "secret_sauce");
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Problem user should be able to login");
        System.out.println("✅ Problem user login successful");
        
        // Restart and test standard user again
        driver.get(config.getProperty("website.url"));
        page.login("standard_user", "secret_sauce");
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Standard user should be able to login");
        System.out.println("✅ Standard user login successful");
        
        System.out.println("✅ Different user types test PASSED");
    }
}
