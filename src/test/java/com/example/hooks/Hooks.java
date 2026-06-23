package com.example.hooks;

import com.example.config.DriverFactory;
import com.example.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    @Before
    public void startBrowser() {
        DriverManager.setDriver(DriverFactory.createDriver());
    }

    @After
    public void stopBrowser() {
        DriverManager.quitDriver();
    }
}
