package com.example.afw.tests.DataProviders;

import java.util.HashMap;

import org.testng.annotations.DataProvider;

public class DataProviders {
        @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        HashMap<String, String> login1 = new HashMap<>();
        login1.put("username", "admin");
        login1.put("password", "admin123");

        HashMap<String, String> login2 = new HashMap<>();
        login2.put("username", "user1");
        login2.put("password", "pass1");

        return new Object[][] {
                { login1 },
                { login2 }
        };
}
}
