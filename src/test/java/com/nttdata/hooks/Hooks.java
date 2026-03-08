package com.nttdata.hooks;

import com.nttdata.core.DriverManager;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;


public class Hooks {

    @AfterStep
    public void takeScreenshot(Scenario scenario) {

        WebDriver driver = DriverManager.getDriver();

        byte[] screenshot = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.BYTES);

        scenario.attach(screenshot, "image/png", "Paso");
    }
}