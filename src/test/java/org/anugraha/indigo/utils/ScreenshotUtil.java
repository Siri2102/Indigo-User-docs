package org.anugraha.indigo.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    // Core method: now includes status-based folder structure
    public static void captureScreenshot(WebDriver driver, String testName, String status) throws IOException {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        // Set path: test-output/screenshots/{status}/
        String folderPath = "test-output/screenshots/" + status.toLowerCase();
        File destFile = new File(folderPath + "/" + testName + "_" + timeStamp + ".png");

        // Ensure directories exist
        destFile.getParentFile().mkdirs();

        // Save the screenshot
        Files.copy(srcFile.toPath(), destFile.toPath());

        System.out.println("✅ Screenshot saved: " + destFile.getAbsolutePath());
    }

    // Safe wrapper with status argument (use this in listeners)
    public static void safeCaptureScreenshot(WebDriver driver, String testName, String status) {
        try {
            captureScreenshot(driver, testName, status);
        } catch (Exception e) {
            System.err.println("❌ Screenshot failed for: " + testName);
            e.printStackTrace();
        }
    }

    // Overloaded method for backward compatibility (uses 'general' folder)
    public static void safeCaptureScreenshot(WebDriver driver, String testName) {
        safeCaptureScreenshot(driver, testName, "general");
    }
}
