package com.epam.ta.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class DriverFactory {

    private DriverFactory() {}

    public static WebDriver createDriver(String browser) {

        WebDriver driver;
        String browserName = browser == null ? "chrome" : browser.toLowerCase();

        if (browserName.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions opt = new ChromeOptions();
            opt.addArguments("--headless=new");
            opt.addArguments("--no-sandbox");
            opt.addArguments("--disable-dev-shm-usage");

            boolean blockAds = Boolean.parseBoolean(
                System.getProperty("ads.blocking.enabled", "true"));
            if (blockAds) {
                opt.addArguments("--host-resolver-rules=" +
                    "MAP googleads.g.doubleclick.net ~NOTFOUND, " +
                    "MAP doubleclick.net ~NOTFOUND, " +
                    "MAP *.doubleclick.net ~NOTFOUND, " +
                    "MAP pagead2.googlesyndication.com ~NOTFOUND, " +
                    "MAP *.googlesyndication.com ~NOTFOUND, " +
                    "MAP googleadservices.com ~NOTFOUND, " +
                    "MAP *.googleadservices.com ~NOTFOUND");
            }
            System.out.println("Chrome ad-host blocking enabled: " + blockAds);

            driver = new ChromeDriver(opt);
        }

        else if (browserName.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions opt = new FirefoxOptions();
            opt.addArguments("--headless");

            driver = new FirefoxDriver(opt);
        }

        else {
            throw new IllegalArgumentException(
                "Unsupported browser: " + browser);
        }

        return driver;
    }

}