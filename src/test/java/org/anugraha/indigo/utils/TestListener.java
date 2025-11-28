package org.anugraha.indigo.utils;

import org.anugraha.indigo.base.Base;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener extends Base implements ITestListener {

    private WebDriver getActiveDriver() {
        return getDriver(); // Make sure Base exposes 'getDriver()' correctly
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getName();
        System.out.println("❌ Test Failed: " + testName);
        ScreenshotUtil.safeCaptureScreenshot(getActiveDriver(), testName, "failed");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getName();
        System.out.println("✅ Test Passed: " + testName);
        ScreenshotUtil.safeCaptureScreenshot(getActiveDriver(), testName, "passed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getName();
        System.out.println("⏭️ Test Skipped: " + testName);
        ScreenshotUtil.safeCaptureScreenshot(getActiveDriver(), testName, "skipped");
    }

    // Optional overrides for completeness
    @Override public void onTestStart(ITestResult result) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    @Override public void onStart(ITestContext context) {}
    @Override public void onFinish(ITestContext context) {}
}
