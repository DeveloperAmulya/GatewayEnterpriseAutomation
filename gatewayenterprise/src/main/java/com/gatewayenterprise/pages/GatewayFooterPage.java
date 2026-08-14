package com.gatewayenterprise.pages;

import java.util.Arrays;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.gatewayenterprise.base.BasePage;
import com.gatewayenterprise.utils.ExcelUtil;

public class GatewayFooterPage extends BasePage {

    private static final Logger logger =
            LogManager.getLogger(GatewayFooterPage.class);


    // ============================================================
    // NEWSLETTER SECTION
    // ============================================================

    @FindBy(name = "senderEmail")
    private WebElement txtEmail;

    @FindBy(xpath = "//button[text()='SUBSCRIBE']")
    private WebElement btnSubscribe;


    // ============================================================
    // NEWSLETTER SUBSCRIPTION DETAILS
    // ============================================================

    @FindBy(id = "menu-salutation")
    private WebElement drodownSalutation;

    @FindBy(name = "senderFirstName")
    private WebElement firstNameTxt;

    @FindBy(name = "senderLastName")
    private WebElement lastNameTxt;

    @FindBy(name = "senderEmail")
    private WebElement emailTxtRead;

    @FindBy(name = "Country*")
    private WebElement countrySelectdrpdwn;

    @FindBy(name = "State*")
    private WebElement stateSelectdrpdwn;

    @FindBy(name = "City*")
    private WebElement citySelectdrpdwn;

    @FindBy(xpath = "//input[@name='terms']")
    private WebElement termsAndConditionsCheckBox;

    @FindBy(xpath = "//div[@class='recaptcha-checkbox-checkmark' and @role='presentation']")
    private WebElement captchaCheckBox;

    @FindBy(xpath = "//button[contains(text(),'SUBMIT')]")
    private WebElement submitBtn;


    // ============================================================
    // AFTER SUBSCRIPTION
    // ============================================================

    @FindBy(xpath = "//h3[normalize-space()='Thank you for subscribing']")
    private WebElement lblSubscriptionSuccess;

    @FindBy(xpath = "//img[@alt='modal-close-icon']")
    private WebElement subscribeModelClose;


    // ============================================================
    // CONTACT INFORMATION
    // ============================================================

    @FindBy(xpath = "//a[contains(text(),'1-800-111-8251')]")
    private WebElement lblBookingPhone1;

    @FindBy(xpath = "//a[contains(text(),'+91 22660 11825')]")
    private WebElement lblBookingPhone2;

    @FindBy(xpath = "//div[contains(text(),'reservations@ihcltata.com')]")
    private WebElement lblReservationEmail;

    @FindBy(xpath = "//div[contains(text(),'contacttaj@tajhotels.com')]")
    private WebElement lblCustomerSupportEmail;


    // ============================================================
    // QUICK LINKS
    // ============================================================

    @FindBy(xpath = "//a[contains(text(),'Destinations')]")
    private WebElement lnkDestinations;

    @FindBy(xpath = "(//a[contains(text(), 'Hotels')])[1]")
    private WebElement lnkHotels;

    @FindBy(xpath = "//a[contains(text(), 'Offers')]")
    private WebElement lnkOffers;

    @FindBy(xpath = "//a[contains(text(), 'About Gateway')]")
    private WebElement lnkAboutGateway;

    @FindBy(xpath = "//a[contains(text(), 'Weddings')]")
    private WebElement lnkWeddings;

    @FindBy(xpath = "//a[contains(text(), 'Celebrations')]")
    private WebElement lnkCelebrations;

    @FindBy(xpath = "//a[contains(text(), 'Meetings & Conferences')]")
    private WebElement lnkMeetingsAndConferences;

    @FindBy(xpath = "//a[contains(text(), 'Taj InnerCircle NeuPass')]")
    private WebElement lnkNeupass;

    @FindBy(xpath = "//a[contains(text(), 'Blogs')]")
    private WebElement lnkBlogs;

    @FindBy(xpath = "//a[contains(text(), 'Sitemap')]")
    private WebElement lnkSiteMap;

    @FindBy(xpath = "//a[contains(text(), 'Contact Us')]")
    private WebElement lnkContactUs;


    // ============================================================
    // SOCIAL MEDIA
    // ============================================================

    @FindBy(xpath = "//a[contains(@href, 'facebook')]")
    private WebElement iconFacebook;

    @FindBy(xpath = "//a[contains(@href, 'x.com')]")
    private WebElement iconTwitter;

    @FindBy(xpath = "//a[contains(@href, 'instagram')]")
    private WebElement iconInstagram;


    // ============================================================
    // BOTTOM FOOTER LINKS
    // ============================================================

    @FindBy(xpath = "//a[contains(text(), 'Corporate')]")
    private WebElement lnkCorporate;

    @FindBy(xpath = "//a[contains(text(), 'Pressroom')]")
    private WebElement lnkPressRoom;

    @FindBy(xpath = "//a[contains(text(), 'Work With Us')]")
    private WebElement lnkWorkWithUs;

    @FindBy(xpath = "//a[contains(text(), 'Terms of Service')]")
    private WebElement lnkTermsOfServices;

    @FindBy(xpath = "//a[contains(text(), 'Best Rate Guarantee FAQ')]")
    private WebElement lnkAccessibility;

    @FindBy(xpath = "//a[contains(text(), 'Accessibility')]")
    private WebElement lnkInvestorRelations;

    @FindBy(xpath = "//a[contains(text(), 'Investor Relations')]")
    private WebElement lnkPrivacyPolicy;

    @FindBy(xpath = "//a[contains(text(), 'Cookies Policy')]")
    private WebElement lnkCookies;


    // ============================================================
    // FOOTER SECTION
    // ============================================================

    @FindBy(xpath = "//p[contains(text(), 'OUR BRANDS:')]")
    private WebElement brandsSection;

    @FindBy(xpath = "(//span[contains(text(), 'DESTINATIONS')])[2]")
    private WebElement destinationsAccordion;

    @FindBy(xpath = "//span[contains(text(), '© 2026 The Indian Hotels Company Limited. All Rights Reserved.')]")
    private WebElement copyrightText;


    // ============================================================
    // TEST CASE 1
    // VERIFY FOOTER COMPLETE SECTION
    // ============================================================

    public boolean verifyFooterCompleteSection() {

        return actions.isDisplayed(brandsSection)
                && actions.isDisplayed(destinationsAccordion)
                && actions.isDisplayed(copyrightText);
    }


    // ============================================================
    // TEST CASE 2
    // VERIFY FOOTER QUICK LINKS
    // ============================================================

    public boolean verifyFooterQuicklinks() {

        List<WebElement> quickLinks =
                Arrays.asList(
                        lnkDestinations,
                        lnkHotels,
                        lnkOffers,
                        lnkAboutGateway,
                        lnkWeddings,
                        lnkCelebrations,
                        lnkMeetingsAndConferences,
                        lnkNeupass,
                        lnkBlogs,
                        lnkSiteMap,
                        lnkContactUs
                );

        for (WebElement link : quickLinks) {

            if (!actions.isDisplayed(link)) {
                return false;
            }
        }

        return true;
    }


    // ============================================================
    // DYNAMIC FOOTER LINK FINDER
    // ============================================================

    private WebElement getFooterLink(String linkName) {

        logger.info(
                "Searching footer link dynamically: {}",
                linkName
        );

        String xpath =
                "//a[normalize-space()="
                        + xpathLiteral(linkName)
                        + "]";

        By locator =
                By.xpath(xpath);

        List<WebElement> matchingLinks =
                driver.findElements(locator);

        logger.info(
                "Found {} matching element(s) for: {}",
                matchingLinks.size(),
                linkName
        );

        /*
         * Search from the last matching element because
         * the same text may exist in another section.
         */

        for (int i = matchingLinks.size() - 1;
             i >= 0;
             i--) {

            WebElement link =
                    matchingLinks.get(i);

            try {

                if (link.isDisplayed()) {

                    logger.info(
                            "Footer link found dynamically: {}",
                            linkName
                    );

                    return link;
                }

            } catch (Exception e) {

                logger.debug(
                        "Unable to inspect matching element: {}",
                        linkName
                );
            }
        }

        throw new RuntimeException(
                "Footer link not found or not displayed: "
                        + linkName
        );
    }


    // ============================================================
    // XPATH STRING HANDLER
    // ============================================================

    private String xpathLiteral(String text) {

        if (!text.contains("'")) {
            return "'" + text + "'";
        }

        if (!text.contains("\"")) {
            return "\"" + text + "\"";
        }

        String[] parts =
                text.split("'");

        StringBuilder xpath =
                new StringBuilder("concat(");

        for (int i = 0;
             i < parts.length;
             i++) {

            if (i > 0) {
                xpath.append(", \"'\", ");
            }

            xpath.append("'")
                    .append(parts[i])
                    .append("'");
        }

        xpath.append(")");

        return xpath.toString();
    }


    // ============================================================
    // URL VALIDATION
    // ============================================================

    private boolean verifyExpectedUrl(String expectedUrl) {

        try {

            waitutils.waitForPageLoad();

            String actualUrl =
                    driver.getCurrentUrl();

            logger.info(
                    "Expected URL: {}",
                    expectedUrl
            );

            logger.info(
                    "Actual URL: {}",
                    actualUrl
            );

            return actualUrl.equals(expectedUrl);

        } catch (Exception e) {

            logger.error(
                    "Exception during URL validation",
                    e
            );

            return false;
        }
    }


    // ============================================================
    // STABILIZED IMAGE VALIDATION
    // ============================================================

    private boolean verifyAllImagesLoaded() {

        boolean allImagesValid = true;

        try {

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // --------------------------------------------------------
            // STEP 1: Progressively scroll through the complete page.
            // This is important for lazy-loaded images.
            // --------------------------------------------------------

            scrollPageForLazyImages();


            // --------------------------------------------------------
            // STEP 2: Return to top after lazy loading.
            // --------------------------------------------------------

            js.executeScript(
                    "window.scrollTo(0, 0);"
            );

            sleep(1000);


            // --------------------------------------------------------
            // STEP 3: Collect images AFTER scrolling.
            // --------------------------------------------------------

            List<WebElement> images =
                    driver.findElements(
                            By.tagName("img")
                    );

            logger.info(
                    "Total <img> elements found after lazy-load scroll: {}",
                    images.size()
            );

            if (images.isEmpty()) {

                logger.warn(
                        "No <img> elements found on current page"
                );

                return false;
            }


            int imageNumber = 1;

            int applicationImageCount = 0;

            int skippedTrackingImageCount = 0;

            int passedImageCount = 0;

            int failedImageCount = 0;


            // --------------------------------------------------------
            // STEP 4: Validate every image.
            // --------------------------------------------------------

            for (WebElement image : images) {

                try {

                    String src =
                            getImageSource(image);

                    String alt =
                            image.getAttribute("alt");


                    // ------------------------------------------------
                    // Tracking / analytics images
                    // ------------------------------------------------

                    if (isTrackingImage(src)) {

                        logger.info(
                                "Image {} SKIPPED - tracking/analytics image | src={}",
                                imageNumber,
                                src
                        );

                        skippedTrackingImageCount++;

                        imageNumber++;

                        continue;
                    }


                    applicationImageCount++;

                    logger.info(
                            "Validating application image {} | alt='{}' | src={}",
                            imageNumber,
                            alt,
                            src
                    );


                    // ------------------------------------------------
                    // No usable source
                    // ------------------------------------------------

                    if (src == null
                            || src.trim().isEmpty()) {

                        logger.error(
                                "Image {} FAILED - no usable image source found | alt='{}'",
                                imageNumber,
                                alt
                        );

                        failedImageCount++;

                        allImagesValid = false;

                        imageNumber++;

                        continue;
                    }


                    // ------------------------------------------------
                    // Wait/retry for image to become loaded
                    // ------------------------------------------------

                    boolean imageLoaded =
                            waitForImageToLoad(
                                    image
                            );


                    if (imageLoaded) {

                        logger.info(
                                "Image {} PASSED - image loaded successfully | src={}",
                                imageNumber,
                                src
                        );

                        passedImageCount++;

                    } else {

                        logger.error(
                                "Image {} FAILED - image did not load successfully | src={}",
                                imageNumber,
                                src
                        );

                        failedImageCount++;

                        allImagesValid = false;
                    }

                } catch (Exception e) {

                    logger.error(
                            "Exception while validating image {}",
                            imageNumber,
                            e
                    );

                    failedImageCount++;

                    allImagesValid = false;
                }

                imageNumber++;
            }


            // --------------------------------------------------------
            // IMAGE SUMMARY
            // --------------------------------------------------------

            logger.info(
                    "=================================================="
            );

            logger.info(
                    "Application images validated: {}",
                    applicationImageCount
            );

            logger.info(
                    "Images passed: {}",
                    passedImageCount
            );

            logger.info(
                    "Images failed: {}",
                    failedImageCount
            );

            logger.info(
                    "Tracking/analytics images skipped: {}",
                    skippedTrackingImageCount
            );

            logger.info(
                    "Overall application image validation result: {}",
                    allImagesValid
            );

            logger.info(
                    "=================================================="
            );

        } catch (Exception e) {

            logger.error(
                    "Exception while validating images on page",
                    e
            );

            return false;
        }

        return allImagesValid;
    }


    // ============================================================
    // PROGRESSIVE SCROLL FOR LAZY-LOADED IMAGES
    // ============================================================

    private void scrollPageForLazyImages() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        try {

            logger.info(
                    "Starting progressive page scroll for lazy-loaded images"
            );

            long pageHeight =
                    ((Number) js.executeScript(
                            "return Math.max("
                                    + "document.body.scrollHeight,"
                                    + "document.documentElement.scrollHeight"
                                    + ");"
                    )).longValue();

            long viewportHeight =
                    ((Number) js.executeScript(
                            "return window.innerHeight;"
                    )).longValue();

            long currentPosition = 0;

            int safetyCounter = 0;

            while (currentPosition < pageHeight
                    && safetyCounter < 100) {

                js.executeScript(
                        "window.scrollTo(0, arguments[0]);",
                        currentPosition
                );

                sleep(700);

                currentPosition +=
                        Math.max(
                                viewportHeight - 150,
                                300
                        );

                safetyCounter++;

                pageHeight =
                        ((Number) js.executeScript(
                                "return Math.max("
                                        + "document.body.scrollHeight,"
                                        + "document.documentElement.scrollHeight"
                                        + ");"
                        )).longValue();
            }

            // Final bottom position
            js.executeScript(
                    "window.scrollTo(0, document.body.scrollHeight);"
            );

            sleep(1500);

            logger.info(
                    "Progressive lazy-load image scroll completed"
            );

        } catch (Exception e) {

            logger.error(
                    "Exception during progressive image scroll",
                    e
            );
        }
    }


    // ============================================================
    // GET IMAGE SOURCE
    // ============================================================

    private String getImageSource(WebElement image) {

        String src =
                image.getAttribute("src");

        if (src != null
                && !src.trim().isEmpty()) {

            return src;
        }


        // ----------------------------------------------------------
        // Lazy-loading attribute
        // ----------------------------------------------------------

        String dataSrc =
                image.getAttribute("data-src");

        if (dataSrc != null
                && !dataSrc.trim().isEmpty()) {

            return dataSrc;
        }


        // ----------------------------------------------------------
        // Common lazy-loading attribute
        // ----------------------------------------------------------

        String lazySrc =
                image.getAttribute("data-lazy-src");

        if (lazySrc != null
                && !lazySrc.trim().isEmpty()) {

            return lazySrc;
        }


        // ----------------------------------------------------------
        // Another common lazy-loading attribute
        // ----------------------------------------------------------

        String originalSrc =
                image.getAttribute("data-original");

        if (originalSrc != null
                && !originalSrc.trim().isEmpty()) {

            return originalSrc;
        }


        // ----------------------------------------------------------
        // srcset
        // ----------------------------------------------------------

        String srcSet =
                image.getAttribute("srcset");

        if (srcSet != null
                && !srcSet.trim().isEmpty()) {

            return srcSet;
        }


        // ----------------------------------------------------------
        // data-srcset
        // ----------------------------------------------------------

        String dataSrcSet =
                image.getAttribute("data-srcset");

        if (dataSrcSet != null
                && !dataSrcSet.trim().isEmpty()) {

            return dataSrcSet;
        }

        return "";
    }


    // ============================================================
    // WAIT FOR IMAGE TO LOAD
    // ============================================================

    private boolean waitForImageToLoad(
            WebElement image) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        /*
         * Give lazy-loaded images several opportunities to
         * complete before declaring them broken.
         */

        int maxAttempts = 5;

        for (int attempt = 1;
             attempt <= maxAttempts;
             attempt++) {

            try {

                Boolean complete =
                        (Boolean) js.executeScript(
                                "return arguments[0].complete;",
                                image
                        );

                Long naturalWidth =
                        ((Number) js.executeScript(
                                "return arguments[0].naturalWidth || 0;",
                                image
                        )).longValue();

                Long naturalHeight =
                        ((Number) js.executeScript(
                                "return arguments[0].naturalHeight || 0;",
                                image
                        )).longValue();


                logger.debug(
                        "Image load attempt {} | complete={} | naturalWidth={} | naturalHeight={}",
                        attempt,
                        complete,
                        naturalWidth,
                        naturalHeight
                );


                if (Boolean.TRUE.equals(complete)
                        && naturalWidth > 0
                        && naturalHeight > 0) {

                    return true;
                }


                // ----------------------------------------------------
                // If image is currently in viewport, trigger lazy
                // loading by scrolling it into view.
                // ----------------------------------------------------

                js.executeScript(
                        "arguments[0].scrollIntoView({"
                                + "behavior:'instant',"
                                + "block:'center'"
                                + "});",
                        image
                );

                sleep(800);


            } catch (Exception e) {

                logger.debug(
                        "Image load attempt {} failed temporarily",
                        attempt,
                        e
                );

                sleep(500);
            }
        }

        return false;
    }


    // ============================================================
    // TRACKING / ANALYTICS IMAGE IDENTIFICATION
    // ============================================================

    private boolean isTrackingImage(String src) {

        if (src == null
                || src.trim().isEmpty()) {

            return false;
        }

        String source =
                src.toLowerCase();

        return source.contains("bat.bing.com")
                || source.contains("google-analytics.com")
                || source.contains("googletagmanager.com")
                || source.contains("doubleclick.net")
                || source.contains("facebook.com/tr")
                || source.contains("connect.facebook.net")
                || source.contains("analytics");
    }


    // ============================================================
    // SAFE SLEEP
    // ============================================================

    private void sleep(long milliseconds) {

        try {

            Thread.sleep(milliseconds);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            logger.debug(
                    "Thread interrupted during image validation wait"
            );
        }
    }


    // ============================================================
    // FOOTER VALIDATION
    // ============================================================

    private boolean verifyFooterExists() {

        try {

            By footerBrandLocator =
                    By.xpath(
                            "//p[contains(normalize-space(), 'OUR BRANDS:')]"
                    );

            By footerCopyrightLocator =
                    By.xpath(
                            "//span[contains(normalize-space(), 'All Rights Reserved')]"
                    );

            boolean brandExists =
                    !driver.findElements(
                            footerBrandLocator
                    ).isEmpty();

            boolean copyrightExists =
                    !driver.findElements(
                            footerCopyrightLocator
                    ).isEmpty();

            logger.info(
                    "Footer brand section present: {}",
                    brandExists
            );

            logger.info(
                    "Footer copyright section present: {}",
                    copyrightExists
            );

            return brandExists || copyrightExists;

        } catch (Exception e) {

            logger.error(
                    "Exception while checking footer existence",
                    e
            );

            return false;
        }
    }


    // ============================================================
    // SCROLL FULL PAGE
    // ============================================================

    private void scrollToBottom() {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        long previousHeight = 0;

        long currentHeight =
                ((Number) js.executeScript(
                        "return Math.max("
                                + "document.body.scrollHeight,"
                                + "document.documentElement.scrollHeight"
                                + ");"
                )).longValue();

        int safetyCounter = 0;

        while (currentHeight != previousHeight
                && safetyCounter < 30) {

            previousHeight =
                    currentHeight;

            js.executeScript(
                    "window.scrollTo(0, document.body.scrollHeight);"
            );

            sleep(1000);

            currentHeight =
                    ((Number) js.executeScript(
                            "return Math.max("
                                    + "document.body.scrollHeight,"
                                    + "document.documentElement.scrollHeight"
                                    + ");"
                    )).longValue();

            safetyCounter++;
        }

        logger.info(
                "Full page scrolling completed"
        );
    }


    // ============================================================
    // MAIN DYNAMIC FOOTER NAVIGATION METHOD
    //
    // Excel:
    // Column A = ElementName
    // Column B = ExpectedURL
    //
    // For every footer link:
    // 1. Read Excel
    // 2. Find footer link dynamically
    // 3. Click
    // 4. Validate URL
    // 5. Scroll full page
    // 6. Validate images
    // 7. Validate footer
    //
    // NO LINK VALIDATION
    // NO BACK NAVIGATION BETWEEN NORMAL LINKS
    //
    // Manage Your Bookings is removed.
    // ============================================================

    public boolean verifyFooterLinkNavigation() {

        boolean overallResult = true;

        String fileName =
                "testdata.xlsx";

        String sheetName =
                "FooterLinks";

        try {

            int lastRow =
                    ExcelUtil.getRowCount(
                            fileName,
                            sheetName
                    );

            logger.info(
                    "Total Excel data rows: {}",
                    lastRow
            );


            // ========================================================
            // ROW 0 = HEADER
            // ROW 1 ONWARD = DATA
            // ========================================================

            int endRow =
                    lastRow;


            for (int row = 1;
                 row <= endRow;
                 row++) {


                // ====================================================
                // READ ELEMENT NAME
                // ====================================================

                String elementName =
                        ExcelUtil.getCellData(
                                fileName,
                                sheetName,
                                row,
                                0
                        );


                // ====================================================
                // READ EXPECTED URL
                // ====================================================

                String expectedUrl =
                        ExcelUtil.getCellData(
                                fileName,
                                sheetName,
                                row,
                                1
                        );


                // ====================================================
                // VALIDATE ELEMENT NAME
                // ====================================================

                if (elementName == null
                        || elementName.isBlank()) {

                    logger.error(
                            "Element name is empty in Excel row: {}",
                            row
                    );

                    overallResult = false;

                    continue;
                }


                // ====================================================
                // VALIDATE EXPECTED URL
                // ====================================================

                if (expectedUrl == null
                        || expectedUrl.isBlank()) {

                    logger.error(
                            "Expected URL is empty for: {}",
                            elementName
                    );

                    overallResult = false;

                    continue;
                }


                logger.info(
                        "=================================================="
                );

                logger.info(
                        "Processing Excel Row: {}",
                        row
                );

                logger.info(
                        "Element Name: {}",
                        elementName
                );

                logger.info(
                        "Expected URL: {}",
                        expectedUrl
                );


                // ====================================================
                // STEP 1
                // SCROLL TO FOOTER
                // ====================================================

                logger.info(
                        "Scrolling to footer to find: {}",
                        elementName
                );

                scrollToBottom();


                // ====================================================
                // STEP 2
                // FIND FOOTER LINK
                // ====================================================

                WebElement footerLink;

                try {

                    footerLink =
                            getFooterLink(
                                    elementName
                            );

                } catch (Exception e) {

                    logger.error(
                            "Footer link not found: {}",
                            elementName,
                            e
                    );

                    overallResult = false;

                    continue;
                }


                // ====================================================
                // STEP 3
                // CLICK FOOTER LINK
                // ====================================================

                String beforeClickUrl =
                        driver.getCurrentUrl();

                logger.info(
                        "URL before clicking {}: {}",
                        elementName,
                        beforeClickUrl
                );

                try {

                    logger.info(
                            "Clicking footer link: {}",
                            elementName
                    );

                    actions.click(footerLink);


                    // Wait until URL changes

                    waitutils.getFluentWait().until(
                            driver ->
                                    !driver.getCurrentUrl()
                                            .equals(beforeClickUrl)
                    );

                    waitutils.waitForPageLoad();

                    logger.info(
                            "URL after clicking {}: {}",
                            elementName,
                            driver.getCurrentUrl()
                    );

                } catch (Exception e) {

                    logger.error(
                            "Unable to navigate after clicking footer link: {}",
                            elementName,
                            e
                    );

                    overallResult = false;

                    continue;
                }


                // ====================================================
                // STEP 4
                // URL VALIDATION
                // ====================================================

                boolean urlResult =
                        verifyExpectedUrl(
                                expectedUrl
                        );

                if (urlResult) {

                    logger.info(
                            "URL validation PASSED: {}",
                            elementName
                    );

                } else {

                    logger.error(
                            "URL validation FAILED: {}",
                            elementName
                    );

                    overallResult = false;
                }


                // ====================================================
                // STEP 5
                // SCROLL FULL PAGE
                // ====================================================

                logger.info(
                        "Starting full page scroll for: {}",
                        elementName
                );

                scrollToBottom();


                // ====================================================
                // STEP 6
                // IMAGE VALIDATION
                // ====================================================

                logger.info(
                        "Starting stabilized image validation for: {}",
                        elementName
                );

                boolean imageResult =
                        verifyAllImagesLoaded();

                if (imageResult) {

                    logger.info(
                            "Image validation PASSED: {}",
                            elementName
                    );

                } else {

                    logger.error(
                            "Image validation FAILED: {}",
                            elementName
                    );

                    overallResult = false;
                }


                // ====================================================
                // STEP 7
                // FOOTER VALIDATION
                // ====================================================

                logger.info(
                        "Verifying footer on current page: {}",
                        elementName
                );

                boolean footerResult =
                        verifyFooterExists();

                if (footerResult) {

                    logger.info(
                            "Footer validation PASSED on: {}",
                            driver.getCurrentUrl()
                    );

                } else {

                    logger.error(
                            "Footer validation FAILED on: {}",
                            driver.getCurrentUrl()
                    );

                    overallResult = false;
                }


                // ====================================================
                // STEP 8
                // NEXT EXCEL ROW
                //
                // IMPORTANT:
                // No Back navigation here.
                //
                // The next footer link is selected from the
                // CURRENT page.
                // ====================================================

                logger.info(
                        "Completed validation for: {}",
                        elementName
                );

                logger.info(
                        "Moving to next Excel footer link."
                );

                logger.info(
                        "=================================================="
                );
            }


        } catch (Exception e) {

            logger.error(
                    "Exception during dynamic footer navigation validation",
                    e
            );

            overallResult = false;
        }


        return overallResult;
    }
}