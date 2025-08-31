package com.example.afw.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.example.afw.reports.ExtentManager;
import com.example.afw.utils.ScreenshotUtil;
import org.testng.*;

public class TestListener implements ITestListener, ISuiteListener {
    private static final ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();
    private ExtentReports extent;

    @Override public void onStart(ISuite suite) { extent = ExtentManager.get(); }
    @Override public void onFinish(ISuite suite) { extent.flush(); }

    @Override public void onTestStart(ITestResult result) {
        tlTest.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override public void onTestSuccess(ITestResult result) {
        tlTest.get().pass("Passed");
    }

    @Override public void onTestFailure(ITestResult result) {
        String path = ScreenshotUtil.takePng(result.getMethod().getMethodName());
        tlTest.get().fail(result.getThrowable());
        if (path != null) tlTest.get().addScreenCaptureFromPath(path);
        // Also embed base64 (nice in CI logs)
        tlTest.get().addScreenCaptureFromBase64String(ScreenshotUtil.takeBase64());
    }

    @Override public void onTestSkipped(ITestResult result) { tlTest.get().skip("Skipped"); }
}
