package com.example.afw.core;

import com.example.afw.utils.Config;
//import com.example.afw.reports.ExtentManager;
import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import com.example.afw.utils.Log;
import org.apache.logging.log4j.Logger;

public class BaseTest {

    protected Logger logger = Log.getLogger(this.getClass());

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver(Config.browser(), Config.headless());
        DriverManager.getDriver().get(Config.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quit();
        // flush handled in listener at suite end
    }
}
