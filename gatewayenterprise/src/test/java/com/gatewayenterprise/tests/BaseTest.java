package com.gatewayenterprise.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.gatewayenterprise.config.ConfigReader;
import com.gatewayenterprise.driver.DriverFactory;
import com.gatewayenterprise.driver.DriverManager;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setup(String browser) {

        DriverFactory.initDriver(browser);

        DriverManager.getDriver()
                .get(ConfigReader.getProperty("url"));
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}