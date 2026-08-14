package com.gatewayenterprise.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.gatewayenterprise.driver.DriverManager;

public class ScreenshotUtils {

    public static String captureScreenshot(String testName){

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss")
        .format(new Date());

        String screenshotName = testName + "_" + timestamp + ".png";

        String screenshotDirectory = System.getProperty("user.dir") + "/reports/screenshots";

        Path directory = Paths.get(screenshotDirectory);
        
        try{
            Files.createDirectories(directory);

            File sourceFile = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);
                
            Path destination = directory.resolve(screenshotName);

            Files.copy(sourceFile.toPath(),
        destination);

        return destination.toString();
            } catch(IOException e){

                throw new RuntimeException(
                    "Unable to capture screenshot for test: " + testName, e
                );

            }
        
    }
}
