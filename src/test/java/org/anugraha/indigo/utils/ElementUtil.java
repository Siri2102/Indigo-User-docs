// Utility class: ElementUtil.java
package org.anugraha.indigo.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Utility class for safe element interactions.
 * Supports stale element handling, retries, hover, scrolling,
 * and fallback JS clicks.
 */
public class ElementUtil {

    private WebDriver driver;
    private WebDriverWait wait;

    public ElementUtil(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== CLICK METHODS =====

    /**
     * Click element (WebElement) safely with retries and JS fallback
     */
    public void clickWhenReady(WebElement element) {
        int attempts = 3;
        while (attempts > 0) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(element));
                element.click();
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ StaleElementReferenceException on WebElement, retrying... Attempts left: " + (attempts - 1));
            } catch (ElementClickInterceptedException e) {
                System.out.println("⚠️ ElementClickInterceptedException, trying JS click...");
                scrollIntoView(element);
                forceClick(element);
                return;
            }
            attempts--;
        }
        throw new RuntimeException("❌ Failed to click after retries (WebElement)");
    }

    /**
     * Click element (By locator) safely with retries and JS fallback
     */
    public void clickWhenReady(By locator) {
        int attempts = 3;
        while (attempts > 0) {
            try {
                WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
                element.click();
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ StaleElementReferenceException on locator, retrying... Attempts left: " + (attempts - 1));
            } catch (ElementClickInterceptedException e) {
                System.out.println("⚠️ ElementClickInterceptedException, trying JS click...");
                WebElement element = driver.findElement(locator);
                scrollIntoView(element);
                forceClick(element);
                return;
            }
            attempts--;
        }
        throw new RuntimeException("❌ Failed to click after retries: " + locator);
    }

    /**
     * Force click with JavaScript (last resort)
     */
    public void forceClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // ===== SEND KEYS METHODS =====

    /**
     * Send keys to WebElement safely with retries
     */
    public void sendKeys(WebElement element, String value) {
        int attempts = 3;
        while (attempts > 0) {
            try {
                clickWhenReady(element);
                element.clear();
                element.sendKeys(value);
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ Retrying sendKeys on WebElement... Attempts left: " + (attempts - 1));
            }
            attempts--;
        }
        throw new RuntimeException("❌ Failed to send keys after retries (WebElement)");
    }

    /**
     * Send keys to element located by By locator safely with retries
     */
    public void sendKeys(By locator, String value) {
        int attempts = 3;
        while (attempts > 0) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                element.clear();
                element.sendKeys(value);
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ Retrying sendKeys on locator... Attempts left: " + (attempts - 1));
            }
            attempts--;
        }
        throw new RuntimeException("❌ Failed to send keys after retries: " + locator);
    }

    // ===== UTILS =====

    /**
     * Scroll element into view (center of viewport)
     */
    public void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    /**
     * Hover over element
     */
    public void hover(WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * Wait for visibility of element
     */
    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element presence in DOM
     */
    public WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Wait for element to disappear
     */
    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}

