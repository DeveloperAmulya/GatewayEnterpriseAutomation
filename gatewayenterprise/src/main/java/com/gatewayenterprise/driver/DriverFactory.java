package com.gatewayenterprise.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import com.gatewayenterprise.config.ConfigReader;
import com.gatewayenterprise.factory.BrowserFactory;

public final class DriverFactory {

    private DriverFactory() {
    }


    // ============================================================
    // DEFAULT DRIVER INITIALIZATION
    // Used for normal/sequential execution
    // ============================================================

    public static void initDriver() {

        String browser =
                ConfigReader.getProperty("browser");

        System.out.println(
                "========== BROWSER FROM CONFIG = "
                        + browser
                        + " =========="
        );

        boolean headless =
                ConfigReader.getBoolean("headless");

        boolean incognito =
                ConfigReader.getBoolean("incognito");

        boolean maximize =
                ConfigReader.getBoolean("maximize");

        WebDriver driver =
                BrowserFactory.createBrowser(
                        browser,
                        headless,
                        incognito
                );

        DriverManager.setDriver(driver);

        configureBrowser(maximize);
    }


    // ============================================================
    // PARAMETERIZED DRIVER INITIALIZATION
    // Used for TestNG parallel execution
    // ============================================================

    public static void initDriver(String browser) {

        System.out.println(
                "========== BROWSER FROM TESTNG = "
                        + browser
                        + " =========="
        );

        boolean headless =
                ConfigReader.getBoolean("headless");

        boolean incognito =
                ConfigReader.getBoolean("incognito");

        boolean maximize =
                ConfigReader.getBoolean("maximize");

        WebDriver driver =
                BrowserFactory.createBrowser(
                        browser,
                        headless,
                        incognito
                );

        DriverManager.setDriver(driver);

        configureBrowser(maximize);
    }


    // ============================================================
    // BROWSER CONFIGURATION
    // ============================================================

    private static void configureBrowser(
            boolean maximize) {

        WebDriver driver =
                DriverManager.getDriver();

        if (maximize) {

            driver.manage()
                    .window()
                    .maximize();
        }

        driver.manage()
                .deleteAllCookies();

        driver.manage()
                .timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(
                                ConfigReader.getInt(
                                        "implicit.wait"
                                )
                        )
                );

        driver.manage()
                .timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(
                                ConfigReader.getInt(
                                        "page.load.timeout"
                                )
                        )
                );
    }


    // ============================================================
    // QUIT DRIVER
    // ============================================================

    public static void quitDriver() {

        if (DriverManager.getDriver() != null) {

            DriverManager.getDriver().quit();

            DriverManager.unload();
        }
    }
}