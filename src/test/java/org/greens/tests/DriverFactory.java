package org.greens.tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.WebDriver;

public final class DriverFactory {

    private DriverFactory() {
        // Utility class
    }

    public static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();

        String headless = System.getProperty("headless", "false");
        if (Boolean.parseBoolean(headless)) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--window-size=1440,900");
        options.addArguments("--disable-notifications");

        // Selenium Manager resolves/downloads a compatible driver automatically.
        return new ChromeDriver(options);
    }
}
