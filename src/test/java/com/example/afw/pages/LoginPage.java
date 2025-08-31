package com.example.afw.pages;

//import com.example.afw.core.DriverManager;
import com.example.afw.utils.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;

public class LoginPage {
        private final WebDriver driver;

    // constructor injection
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    //private final By flash = By.id("flash");

    public void login(String user, String pass) {
        Waits.visible(username);
        driver.findElement(username).sendKeys(user);
        Waits.visible(password);
        driver.findElement(password).sendKeys(pass);
        Waits.visible(loginBtn);
        driver.findElement(loginBtn).click();

    }
}
