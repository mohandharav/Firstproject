package org.greens.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExampleWebsiteTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverFactory.createChromeDriver();
    }

    @Test
    public void verifyExampleWebsiteTitle() throws InterruptedException {
    	
    	System.out.println("TestNG Java Version: " + System.getProperty("java.version"));
    	
        driver.get("https://www.example.com");

        Assert.assertEquals(
                driver.getTitle(),
                "Example Domain",
                "The page title should match"
        );
        
        Thread.sleep(3000);
    }
    
    @Test
    public void verifyPageTitle() {

        driver.get("https://www.example.com");

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "Google",
                "Page title is incorrect");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
