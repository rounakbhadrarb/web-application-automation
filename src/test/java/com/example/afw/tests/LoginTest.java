package com.example.afw.tests;

import com.example.afw.core.BaseTest;
import com.example.afw.core.DriverManager;
import com.example.afw.pages.LoginPage;
//import com.example.afw.tests.DataProviders.DataProviders;
import com.example.afw.utils.Waits;

//import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
//import org.openqa.selenium.WebElement;
//import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void loginTest() {
        WebDriver driver = DriverManager.getDriver();
        LoginPage lp = new LoginPage(driver);
        logger.info("Starting Login Test");


        String username = driver.findElement(By.id("login_credentials")).getText().split("\\n")[1].trim();
        String text = driver.findElement(By.className("login_password")).getText().trim();
        String password = text.split("\n")[1].replace("\"", "");
        logger.info("The Password is " + password);

        lp.login(username,password);

        String actualTitle = driver.getTitle();

        Assert.assertTrue(actualTitle.contains("Swag Labs"), "Login failed!");

        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        logger.info("Login Test completed successfully!");
        
    }
}
