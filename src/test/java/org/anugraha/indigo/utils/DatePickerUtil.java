package org.anugraha.indigo.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DatePickerUtil {

    WebDriver driver;

    public DatePickerUtil(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Set date in a date field using sendKeys or JavaScript (if sendKeys fails).
     *
     * @param locator By locator of the date input field
     * @param date    Date string (format must match backend, e.g., "2025-08-19" or "19/08/2025")
     */
    public void setDate(By locator, String date) {
        WebElement dateField = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        try {
            // Try clearing and sending date normally
            dateField.clear();
            dateField.sendKeys(date);
            dateField.sendKeys(Keys.TAB); // close calendar if it opens
        } catch (Exception e) {
            // If normal sendKeys doesn’t work, fall back to JavaScript
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].value='" + date + "';", dateField);
            js.executeScript("arguments[0].dispatchEvent(new Event('change'));", dateField);
        }
    }
}

