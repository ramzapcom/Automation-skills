# 🛒 E-commerce Selenium Framework

A **simple and clear** Selenium framework designed for beginners to learn e-commerce automation testing.

## 🎯 What This Framework Does

- **Automates Sauce Demo** e-commerce website
- **Covers complete user journey**: Login → Browse → Add to Cart → Checkout
- **Simple, readable code** perfect for beginners
- **15+ test cases** covering all major e-commerce scenarios

## � Project Structure (Simple & Clean)

```
selenium-framework/
├── 📄 pom.xml                    # Maven dependencies (only 3!)
├── 📄 testng.xml                  # Test configuration
├── 📄 config.properties            # Website URL & browser settings
├── 📁 src/
│   ├── main/
│   │   └── java/com/demo/
│   │       ├── base/
│   │       │   └── BaseTest.java        # Simple setup & cleanup
│   │       └── pages/
│   │           └── SauceDemoPage.java   # All page elements & actions
│   └── test/
│       └── java/com/demo/tests/
│           └── EcommerceTest.java     # 15+ test cases
```

## 🚀 Quick Start

### 1. Install Dependencies
```bash
mvn clean install
```

### 2. Run All Tests
```bash
mvn test
```

### 3. Run Specific Test Categories
```bash
# Run only login tests
mvn test -Dtest="Login Tests"

# Run only product tests
mvn test -Dtest="Product Tests"

# Run only smoke tests
mvn test -Dtest="Smoke Tests"
```

## 🧪 Test Cases (15+ Scenarios)

### 🔐 **Login Tests** (3 tests)
- ✅ Valid user login
- ❌ Invalid credentials
- 🔒 Locked out user

### 📦 **Product Tests** (4 tests)
- 📋 Products displayed after login
- 🛒 Add single product to cart
- 🛒 Add multiple products to cart
- 🎯 Add specific products by name

### 🛒 **Cart Tests** (2 tests)
- 🛍️ Navigate to shopping cart
- 📭 Cart is empty initially

### 💳 **Checkout Tests** (3 tests)
- ✅ Complete checkout flow
- ❌ Missing information validation
- ❌ Incomplete information validation

### 🚀 **Smoke Tests** (2 tests)
- 🔥 Complete e-commerce flow (end-to-end)
- 👥 Different user types

## 🌐 Website Under Test

**Sauce Demo** - https://www.saucedemo.com/
- Real e-commerce testing site
- Multiple user types for testing
- Product catalog with inventory
- Shopping cart & checkout flow

## 📊 Test Results

After running tests, check:
- **Console output**: Real-time test progress with emojis ✅❌
- **TestNG reports**: `target/surefire-reports/index.html`

## �️ Configuration

Edit `src/main/resources/config.properties`:
```properties
# Website
website.url=https://www.saucedemo.com/
website.name=Sauce Demo

# Browser
browser=chrome
implicit.wait=10
explicit.wait=30
```

## 🧩 Code Examples

### Simple Login Test
```java
@Test
public void testSuccessfulLogin() {
    SauceDemoPage page = new SauceDemoPage(driver);
    
    // Login
    page.login("standard_user", "secret_sauce");
    
    // Verify
    Assert.assertTrue(page.isLoginSuccessful());
    System.out.println("✅ Login test PASSED");
}
```

### Add Product to Cart
```java
@Test
public void testAddProductToCart() {
    SauceDemoPage page = new SauceDemoPage(driver);
    
    // Login and add product
    page.login("standard_user", "secret_sauce");
    page.addProductToCart("Sauce Labs Backpack");
    
    // Verify cart count
    Assert.assertEquals(page.getCartCount(), "1");
}
```

## 🎓 Perfect for Learning

- **Beginner-friendly**: Simple, clear code
- **Well-commented**: Every step explained
- **Real scenarios**: Actual e-commerce workflows
- **Progressive complexity**: From basic to advanced
- **Visual feedback**: Console emojis show progress

## 🔧 Customization

### Add New Test
```java
@Test
public void myNewTest() {
    SauceDemoPage page = new SauceDemoPage(driver);
    
    // Your test logic here
    
    System.out.println("✅ My test PASSED");
}
```

### Change Website
Update `config.properties`:
```properties
website.url=https://your-ecommerce-site.com/
```

## 🎯 Key Learning Points

1. **Page Object Model**: Clean separation of pages and logic
2. **TestNG Framework**: Professional test structure
3. **WebDriver Management**: Automatic browser setup
4. **Assertions**: Proper test verification
5. **Configuration**: External settings management

## 🚀 Run Your First Test

```bash
# Quick smoke test - covers everything!
mvn test -Dtest="Smoke Tests"

# Or run a single test
mvn test -Dtest=EcommerceTest#testSuccessfulLogin
```

## 📈 What You'll Learn

- ✅ Selenium WebDriver basics
- ✅ Page Object Model design
- ✅ TestNG framework usage
- ✅ E-commerce testing patterns
- ✅ Test automation best practices
- ✅ Configuration management
- ✅ Assertion techniques

---

**🎉 Perfect for beginners to master e-commerce automation!**
