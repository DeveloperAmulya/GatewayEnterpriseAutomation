package com.gatewayenterprise.Listeners;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentTest;
import com.gatewayenterprise.reports.ExtentManager;
import com.gatewayenterprise.utils.ScreenshotUtils;

import io.qameta.allure.Allure;

public class ExtentListener implements ITestListener {

    // ============================================================
    // THREAD-SAFE EXTENT TEST
    // Each parallel thread gets its own ExtentTest instance.
    // ============================================================

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();


    // ============================================================
    // SUITE START
    // ============================================================

    @Override
    public void onStart(ITestContext context) {

        ExtentManager.getExtentReports();
    }


    // ============================================================
    // TEST START
    // ============================================================

    @Override
    public void onTestStart(ITestResult result) {

        ExtentTest extentTest =
                ExtentManager.getExtentReports()
                        .createTest(
                                result.getMethod()
                                        .getMethodName()
                        );

        test.set(extentTest);

        test.get().info(
                "Test execution started: "
                        + result.getMethod()
                                .getMethodName()
        );

        Allure.step(
                "Test execution started: "
                        + result.getMethod()
                                .getMethodName()
        );
    }


    // ============================================================
    // TEST SUCCESS
    // ============================================================

    @Override
    public void onTestSuccess(ITestResult result) {

        if (test.get() != null) {

            test.get().info(
                    "Test execution completed successfully"
            );

            test.get().pass(
                    "Test Passed"
            );
        }

        Allure.step(
                "Test execution completed successfully"
        );
    }


    // ============================================================
    // TEST FAILURE
    // ============================================================

    @Override
    public void onTestFailure(ITestResult result) {

        if (test.get() != null) {

            test.get().info(
                    "Test execution failed"
            );

            test.get().fail(
                    result.getThrowable()
            );
        }

        Allure.step(
                "Test execution failed"
        );


        try {

            String testName =
                    result.getMethod()
                            .getMethodName();


            // ----------------------------------------------------
            // Capture screenshot
            // ----------------------------------------------------

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(
                            testName
                    );


            // ----------------------------------------------------
            // Attach screenshot to Extent
            // ----------------------------------------------------

            if (test.get() != null) {

                test.get()
                        .addScreenCaptureFromPath(
                                screenshotPath,
                                "Failure Screenshot"
                        );
            }


            // ----------------------------------------------------
            // Attach screenshot to Allure
            // ----------------------------------------------------

            byte[] screenshotBytes =
                    Files.readAllBytes(
                            Paths.get(
                                    screenshotPath
                            )
                    );

            Allure.addAttachment(
                    "Failure Screenshot",
                    "image/png",
                    new ByteArrayInputStream(
                            screenshotBytes
                    ),
                    ".png"
            );


        } catch (Exception e) {

            if (test.get() != null) {

                test.get().warning(
                        "Unable to attach failure screenshot: "
                                + e.getMessage()
                );
            }
        }
    }


    // ============================================================
    // TEST SKIPPED
    // ============================================================

    @Override
    public void onTestSkipped(ITestResult result) {

        if (test.get() != null) {

            test.get().skip(
                    "Test Skipped"
            );
        }
    }


    // ============================================================
    // SUITE FINISH
    // ============================================================

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager
                .getExtentReports()
                .flush();

        test.remove();
    }
}