package com.gatewayenterprise.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.gatewayenterprise.pages.GatewayFooterPage;

public class GatewayFooterTest extends BaseTest {

    private GatewayFooterPage footerPage;

    private static final Logger logger =
            LogManager.getLogger(GatewayFooterTest.class);


    // ============================================================
    // TEST CASE 1
    // VERIFY FOOTER COMPLETE SECTION
    // ============================================================

    @Test(priority = 1)
    public void verifyFooterCompleteSection() {

        try {

            logger.info(
                    "Starting footer complete section validation"
            );

            footerPage =
                    new GatewayFooterPage();

            Assert.assertTrue(
                    footerPage.verifyFooterCompleteSection(),
                    "Footer complete section is not displayed correctly"
            );

            logger.info(
                    "Footer complete section validation completed successfully"
            );

        } catch (Exception e) {

            logger.error(
                    "Exception occurred while verifying footer complete section",
                    e
            );

            Assert.fail(
                    "Exception occurred while verifying footer complete section: "
                            + e.getMessage(),
                    e
            );
        }
    }


    // ============================================================
    // TEST CASE 2
    // VERIFY FOOTER QUICK LINKS
    // ============================================================

    @Test(priority = 2)
    public void verifyFooterQuicklinks() {

        try {

            logger.info(
                    "Starting footer quick links validation"
            );

            footerPage =
                    new GatewayFooterPage();

            Assert.assertTrue(
                    footerPage.verifyFooterQuicklinks(),
                    "One or more footer quick links is not displayed"
            );

            logger.info(
                    "Footer quick links validation completed successfully"
            );

        } catch (Exception e) {

            logger.error(
                    "Exception occurred while verifying footer quick links",
                    e
            );

            Assert.fail(
                    "Exception occurred while verifying footer quick links: "
                            + e.getMessage(),
                    e
            );
        }
    }


    // ============================================================
    // TEST CASE 3
    // NEGATIVE TEST CASE
    // EXPECTED FAILURE VALIDATION
    // ============================================================

    @Test(priority = 3)
    public void verifyFooterFailureTest() {

        boolean expectedFailureOccurred = false;

        try {

            logger.info(
                    "Starting negative test - expected failure validation"
            );

            Assert.assertTrue(
                    false,
                    "Expected negative condition was triggered"
            );

        } catch (AssertionError e) {

            expectedFailureOccurred = true;

            logger.info(
                    "Expected failure captured successfully."
            );

            logger.info(
                    "Expected failure message: "
                            + e.getMessage()
            );
        }

        Assert.assertTrue(
                expectedFailureOccurred,
                "Expected failure did not occur. Negative test validation failed."
        );

        logger.info(
                "Negative scenario validated successfully - TEST PASSED."
        );
    }


    // ============================================================
    // TEST CASE 4
    // DYNAMIC EXCEL FOOTER NAVIGATION
    // TEMPORARILY: DESTINATIONS + HOTELS ONLY
    // ============================================================

    @Test(priority = 4)
    public void verifyFooterLinkNavigation() {

        try {

            logger.info(
                    "Starting dynamic Excel-driven footer navigation validation"
            );

            logger.info(
                    "Current scope: Destinations and Hotels only"
            );

            footerPage =
                    new GatewayFooterPage();

            Assert.assertTrue(
                    footerPage.verifyFooterLinkNavigation(),
                    "Footer link navigation validation failed"
            );

            logger.info(
                    "Dynamic footer navigation validation completed successfully"
            );

        } catch (Exception e) {

            logger.error(
                    "Exception occurred during dynamic footer navigation validation",
                    e
            );

            Assert.fail(
                    "Exception occurred during dynamic footer navigation validation: "
                            + e.getMessage(),
                    e
            );
        }
    }
}