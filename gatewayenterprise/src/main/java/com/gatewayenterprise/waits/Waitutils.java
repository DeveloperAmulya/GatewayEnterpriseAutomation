package com.gatewayenterprise.waits;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.WebElement;

import com.gatewayenterprise.config.ConfigReader;
import com.gatewayenterprise.driver.DriverManager;


public class Waitutils {
	
	private final WebDriver driver;
	private final WebDriverWait wait;
	
	public Waitutils() {
		
		this.driver = DriverManager.getDriver();
		
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicit.wait")));
	}

	//wait until element is visible 
	public WebElement waitForVisibility(WebElement element) {
		return wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	
	//wait until locator is visible 
	public WebElement waitForVisibility(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	//wait until webelement is clickable 
	public WebElement waitForClickable(WebElement element) {
		return wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	
	//wait until locator is clckable
	public WebElement waitForClickable(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	//wait until element is present in DOM 
	public WebElement waitForPresence(By locator) {
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	
	//wait until WebElement dissapears 
	public boolean waitForInvisibility(WebElement element) {
		return wait.until(ExpectedConditions.invisibilityOf(element));
	}
	
	//wait until locator dissapear 
	public boolean waitForElementDissapear(By locator) {
		return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}
	
	//wait until expected text is present
	public boolean waitForTextToBePresent(WebElement element, String text) {
		return wait.until(ExpectedConditions.textToBePresentInElement(element, text));	
	}
	
	//wait until expected text is present using locator
	public boolean waitForTextToBePresent(By locator, String text) {
		return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
	}
	
	//wait until alert is present
	public Alert waitForAlert() {
		return wait.until(ExpectedConditions.alertIsPresent());
	}
	
	//wait and switch to frame using framework 
	public WebDriver waitForFrame(WebElement frameElement) {
		return wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
	}
	
	//wait and switch to frame using frame name or id
	public WebDriver waitForFrame(String frameNameOrId) {
		return wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameNameOrId));
	}
	
	//wait and switch to frame using index
	public WebDriver waitForFrame(int frameIndex) {
		return wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameIndex));
	}
	
	//wait until url contains expected text 
	public boolean waitForUrlContains(String partialUrl) {
		return wait.until(ExpectedConditions.urlContains(partialUrl));
	}
	
	//wait until url matches expected text 
	public boolean waitForUrlToBe(String url) {
		return wait.until(ExpectedConditions.urlToBe(url));
	}
	
	// Wait until title contains expected text
	public boolean waitForTitleContains(String title) {

	    return wait.until(ExpectedConditions.titleContains(title));
	}

	//Wait until title matches exactly
	public boolean waitForTitleToBe(String title) {

	    return wait.until(ExpectedConditions.titleIs(title));
	}
	
	//return fluentwait instance 
	public FluentWait<WebDriver> getFluentWait(){
		return new FluentWait<>(driver).withTimeout(Duration.ofSeconds(
				ConfigReader.getInt("explicit.wait")))
				.pollingEvery(Duration.ofMillis(500))
				.ignoring(org.openqa.selenium.NoSuchElementException.class);
	}
	
	//wait until page is completly loaded 
	public void waitForPageLoad() {

	    wait.until(driver -> ((JavascriptExecutor) driver)
	            .executeScript("return document.readyState")
	            .equals("complete"));

	}
}
