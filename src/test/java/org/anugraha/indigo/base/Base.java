package org.anugraha.indigo.base;

import java.time.Duration;
import org.anugraha.indigo.pages.LoginPage;
import org.anugraha.indigo.pages.UserDocs_AdminPage;
import org.anugraha.indigo.pages.UserDocs_TraineePage;
import org.anugraha.indigo.utils.ElementUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;

public class Base {
    protected static WebDriver driver;
    public LoginPage login;
    public UserDocs_TraineePage traineePage;
    public UserDocs_AdminPage adminPage;
    public ElementUtil util;
    
    private static boolean isLoggedIn = false; // ✅ Flag to track login status

    public static WebDriver getDriver() {
        return driver;
    }

    @BeforeClass
    public void setup() {
        try {
            System.setProperty("webdriver.chrome.driver", "C:\\selenium folder\\chromedriver.exe");
            
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--no-sandbox");
            options.addArguments("--remote-allow-origins=*");
            
            driver = new ChromeDriver(options);
            driver.get("https://pprod-6etms.goindigo.in/ITMS/web_tempLandingpage.get");
            driver.manage().window().maximize();
            
            System.out.println("✅ Browser opened successfully");
            
            // ✅ Login once during setup
            performLogin();
            
        } catch (Exception e) {
            System.err.println("❌ Setup failed: " + e.getMessage());
            throw e;
        }
    }
    
    private void performLogin() {
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            
            System.out.println("🔍 Current URL: " + driver.getCurrentUrl());
            System.out.println("🔍 Page Title: " + driver.getTitle());
            
            // Wait for login page elements
            wait.until(ExpectedConditions.or(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input")),
                ExpectedConditions.titleContains("ITMS")
            ));
            
            Thread.sleep(2000);
            
            System.out.println("🔍 Initializing LoginPage...");
            login = new LoginPage(driver);
            
            System.out.println("🔍 Entering credentials...");
            WebElement usernameElem = login.username();
            usernameElem.clear();
            usernameElem.sendKeys("admin");
            System.out.println("✅ Username entered");
            
            WebElement passwordElem = login.password();
            passwordElem.clear();
            passwordElem.sendKeys("Indigo@123");
            System.out.println("✅ Password entered");
            
            login.login().click();
            System.out.println("✅ Login clicked");
            
            // Wait for successful login
            wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("Dashboard"),
                ExpectedConditions.urlContains("dashboard"),
                ExpectedConditions.urlContains("home"),
                ExpectedConditions.urlContains("main")
            ));
            
            System.out.println("✅ Login successful - Current URL: " + driver.getCurrentUrl());
            
            Thread.sleep(3000);
            
            // Initialize page objects
            System.out.println("🔍 Initializing page objects...");
            traineePage = new UserDocs_TraineePage(driver);
            adminPage = new UserDocs_AdminPage(driver);
            util = new ElementUtil(driver);
            System.out.println("✅ All page objects initialized");
            
            isLoggedIn = true; // ✅ Set login flag
            
        } catch (Exception e) {
            System.err.println("❌ Login failed: " + e.getMessage());
            System.err.println("🔍 Current URL: " + driver.getCurrentUrl());
            e.printStackTrace();
            throw new RuntimeException("Login setup failed", e);
        }
    }

    @BeforeMethod
    public void beforeEachTest() {
        try {
            if (isLoggedIn) {
                String currentUrl = driver.getCurrentUrl();
                System.out.println("🔍 Before test - Current URL: " + currentUrl);
                
                // ✅ Navigate to dashboard if not already there
                if (!currentUrl.contains("Dashboard")) {
                    System.out.println("🔄 Navigating back to Dashboard...");
                    driver.get("https://pprod-6etms.goindigo.in/ITMS/Dashboard.get");
                    Thread.sleep(2000);
                    System.out.println("✅ Back on Dashboard");
                }
            } else {
                System.out.println("⚠️ Not logged in, performing login...");
                performLogin();
            }
        } catch (Exception e) {
            System.err.println("❌ Before test setup failed: " + e.getMessage());
        }
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed");
        }
    }
}


