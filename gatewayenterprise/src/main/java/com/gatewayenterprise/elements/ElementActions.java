package com.gatewayenterprise.elements;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import com.gatewayenterprise.driver.DriverManager;
import com.gatewayenterprise.waits.Waitutils;

public class ElementActions {
	
	
	protected final WebDriver driver;
	
	protected final Waitutils waitutils;
	
	
	public ElementActions() {
		
		//object of driver manager class
		this.driver = DriverManager.getDriver();
		
		//object of waitutils class
		this.waitutils = new Waitutils();
	}
	
	
	//basic actions
	
	//click on webelement
	
	public void click(WebElement element) {
		waitutils.waitForClickable(element).click();
	}
	
	//click using locator
	public void click(By locator) {
		waitutils.waitForClickable(locator).click();
	}
	
	//enter text using webelement

	public void enterText(WebElement element, String text) {
		
		WebElement ele = waitutils.waitForVisibility(element);
		
		ele.clear();
		ele.sendKeys(text);
		
	}
	
	//enter text using locator 
	public void enterText(By locator, String text) {
		WebElement ele = waitutils.waitForVisibility(locator);
		
		ele.clear();
		ele.sendKeys(text);
	}
	
	//clear text using webelement
	public void clear(WebElement element) {
		waitutils.waitForVisibility(element).clear();
		
	}
	
	//clear text using locator
	public void clear(By locator) {
		waitutils.waitForVisibility(locator).clear();
	}
	
	//submit using element
	public void submit(WebElement element) {
		waitutils.waitForVisibility(element).submit();
	}
	
	//submit using locators
	public void submit(By locator) {
		waitutils.waitForVisibility(locator).submit();
	}
	
	//get text using webelement
	public String getText(WebElement element) {
		return waitutils.waitForVisibility(element).getText();
	}
	
	//get text using locator 
	public String getText(By locator) {
		return waitutils.waitForVisibility(locator).getText();
	}
	
	//get attribute value using webelement
	public String getAttribute(WebElement element, String attributeName) {
		return waitutils.waitForVisibility(element).getAttribute(attributeName);
	}
	
	//get attribute value using locator 
	public String getAttribute(By locator, String attributeName) {
		return waitutils.waitForVisibility(locator).getAttribute(attributeName);
	}
	
	//get css value using webelement
	public String getCssValue(WebElement element, String propertyName) {
		return waitutils.waitForVisibility(element).getCssValue(propertyName);
	}
	
	//get css value using locator 
	public String getCssValue(By locator, String propertyName) {
		return waitutils.waitForVisibility(locator).getCssValue(propertyName);
	}
	
	//get tag name using element
	public String getTagName(WebElement element) {
		return waitutils.waitForVisibility(element).getTagName();
	}
	
	//get tag name using locator 
	public String getTagName(By locator) {
		return waitutils.waitForVisibility(locator).getTagName();
	}
	
	/* 
	 * Validation methods are isDisplayed(), isEnabled(), isSelected()
	 */
	
	//isDispalyed using webelement
	public boolean isDisplayed(WebElement element) {
		return waitutils.waitForVisibility(element).isDisplayed();
	}
	
	//verify element is displayed using locator
	
	public boolean isDisplayed(By locator) {
		return waitutils.waitForVisibility(locator).isDisplayed();
	}
	
	//isEnabled using webelement
	public boolean isEnabled(WebElement element) {
		return waitutils.waitForVisibility(element).isEnabled();
	}
		
	//verify element is enabled using locator
		
	public boolean isEnabled(By locator) {
		return waitutils.waitForVisibility(locator).isEnabled();
	}
	
	//isSelected using webelement
	public boolean isSelected(WebElement element) {
		return waitutils.waitForVisibility(element).isSelected();
	}
		
	//verify element is selected using locator
		
	public boolean isSelected(By locator) {
		return waitutils.waitForVisibility(locator).isSelected();
	}
	
	
	/* 
	 * Dropdown actions are selectby visible text , by value, by index, getselectedoption, get all optons,
	 */
	
	//select dropdown by visible text using element
	public void selectByVisibleText(WebElement element, String visibleText) {
		
		Select s = new Select(waitutils.waitForVisibility(element));
		
		s.selectByVisibleText(visibleText);
	}
	
	//Select dropdown by visible text using locator
	public void selectByVisibleText(By locator, String visibleText) {
		Select s = new Select(waitutils.waitForVisibility(locator));
		
		s.selectByVisibleText(visibleText);
	}
	

	//select dropdown by value using element
	public void selectByValue(WebElement element, String value) {
		
		Select s = new Select(waitutils.waitForVisibility(element));
		
		s.selectByValue(value);
	}
	
	//Select dropdown by value text using locator
	public void selectByValue(By locator, String value) {
		Select s = new Select(waitutils.waitForVisibility(locator));
		
		s.selectByValue(value);
	}
	

	//select dropdown by index  using element
	public void selectByIndex(WebElement element, int index) {
		
		Select s = new Select(waitutils.waitForVisibility(element));
		
		s.selectByIndex(index);
	}
	
	//Select dropdown by index  using locator
	public void selectByIndex(By locator, int index) {
		Select s = new Select(waitutils.waitForVisibility(locator));
		
		s.selectByIndex(index);
	}
	
	

	//select dropdown by firstselected option   using element
	public void selectFirstSelectedOption(WebElement element) {
		
		Select s = new Select(waitutils.waitForVisibility(element));
		
		s.getFirstSelectedOption();
	}
	
	//Select dropdown by firstselected option  using locator
	public void selectFirstSelectedOption(By locator) {
		Select s = new Select(waitutils.waitForVisibility(locator));
		
		s.getFirstSelectedOption();
	}
	

	//select dropdown by alloptions   using element
	public java.util.List<WebElement> getAllOptions(WebElement element) {

	    Select s =
	            new Select(waitutils.waitForVisibility(element));

	    return s.getOptions();
	}
	
	//Select dropdown by alloptions   using locator
	public java.util.List<WebElement> getAllOptions(By locator){
		Select s = new Select(waitutils.waitForVisibility(locator));
		
		return s.getOptions();
	}
	
	
	/*
	 * Mouse Actions 
	 */
	
	//mouse hover using WebElement
	public void hover(WebElement element) {
		Actions a = new Actions(driver);
		
		a.moveToElement(waitutils.waitForVisibility(element)).perform();
	}
	
	//mouse hover using locator 
	public void hover(By locator) {
		Actions a = new Actions(driver);
		
		a.moveToElement(waitutils.waitForVisibility(locator)).perform();
	}
	//Double click using WebElement
	public void doubleClick(WebElement element) {

	    Actions a = new Actions(driver);

	    a.doubleClick(waitutils.waitForClickable(element)).perform();

	}
	//Double click using locator
	public void doubleClick(By locator) {

	    Actions a = new Actions(driver);

	    a.doubleClick(waitutils.waitForClickable(locator)).perform();

	}
	
	 //Right click using WebElement
	 
	public void rightClick(WebElement element) {

	    Actions a = new Actions(driver);

	    a.contextClick(
	            waitutils.waitForClickable(element))
	            .perform();

	}
	 
	 // Right click using locator
	  
	public void rightClick(By locator) {

	    Actions a = new Actions(driver);

	    a.contextClick(
	            waitutils.waitForClickable(locator))
	            .perform();

	}
	 
	 // Drag and drop
	   
	public void dragAndDrop(WebElement source,
	                        WebElement target) {

	    Actions a = new Actions(driver);

	    a.dragAndDrop(waitutils.waitForVisibility(source),
	    		waitutils.waitForVisibility(target))
	            .perform();

	}
	 
	 // Click and hold using WebElement
	   
	public void clickAndHold(WebElement element) {

	    Actions a = new Actions(driver);

	    a.clickAndHold(waitutils.waitForClickable(element)).perform();

	}
	 
	 // Click and hold using locator
	   
	public void clickAndHold(By locator) {

	    Actions a = new Actions(driver);

	    a.clickAndHold(waitutils.waitForClickable(locator)).perform();

	}
	 
	 // Release mouse using WebElement
	   
	public void release(WebElement element) {

	    Actions a = new Actions(driver);

	    a.release(waitutils.waitForVisibility(element)).perform();

	}
	 
	 // Release mouse using locator
	   
	public void release(By locator) {

	    Actions a = new Actions(driver);

	    a.release(waitutils.waitForVisibility(locator)).perform();

	}
	 
	 // Press Enter using WebElement
	   
	public void pressEnter(WebElement element) {

	    waitutils.waitForVisibility(element)
	            .sendKeys(Keys.ENTER);

	}
	
	 
	 // Press Enter using locator
	   
	public void pressEnter(By locator) {

	    waitutils.waitForVisibility(locator)
	            .sendKeys(Keys.ENTER);

	}
	 
	 // Press Tab using WebElement
	   
	public void pressTab(WebElement element) {

	    waitutils.waitForVisibility(element)
	            .sendKeys(Keys.TAB);

	}
	 
	 // Press Tab using locator
	   
	public void pressTab(By locator) {

	    waitutils.waitForVisibility(locator)
	            .sendKeys(Keys.TAB);

	}
	 
	 // Press Escape using WebElement
	   
	public void pressEscape(WebElement element) {

	    waitutils.waitForVisibility(element)
	            .sendKeys(Keys.ESCAPE);

	}
	 
	 // Press Escape using locator
	   
	public void pressEscape(By locator) {

	    waitutils.waitForVisibility(locator)
	            .sendKeys(Keys.ESCAPE);

	}
}
