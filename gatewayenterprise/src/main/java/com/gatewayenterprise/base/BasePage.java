package com.gatewayenterprise.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.gatewayenterprise.driver.DriverManager;
import com.gatewayenterprise.elements.ElementActions;
import com.gatewayenterprise.waits.Waitutils;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final ElementActions actions;
    protected final Waitutils waitutils;

    protected BasePage(){

        this.driver = DriverManager.getDriver();
        this.actions = new ElementActions();;
        this.waitutils = new Waitutils();

        PageFactory.initElements(driver, this);
    }

}
