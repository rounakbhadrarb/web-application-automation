package com.example.afw.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentManager {
    private static ExtentReports extent;

    public static synchronized ExtentReports get() {
        if (extent == null) {
            new File("reports").mkdirs();
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setReportName("UI Automation");
            spark.config().setDocumentTitle("Test Execution");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Env", "LOCAL");
        }
        return extent;
    }
}
