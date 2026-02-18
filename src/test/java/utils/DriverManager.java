package utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverManager {
    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    public static void initializeDriver() {
        if (driver.get() == null) {
            try {
                UiAutomator2Options options = new UiAutomator2Options();
                options.setPlatformName(ConfigLoader.getProperty("platform.name"));
                options.setDeviceName(ConfigLoader.getProperty("device.name"));
                options.setAutomationName("UiAutomator2");
                options.setAppPackage(ConfigLoader.getProperty("app.package"));
                options.setAppActivity(ConfigLoader.getProperty("app.activity"));
                options.setNoReset(Boolean.parseBoolean(ConfigLoader.getProperty("noReset")));
                options.setFullReset(Boolean.parseBoolean(ConfigLoader.getProperty("fullReset")));
                options.setNewCommandTimeout(Duration.ofSeconds(60));

                AndroidDriver androidDriver = new AndroidDriver(new URL(ConfigLoader.getProperty("appium.url")), options);
                androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                driver.set(androidDriver);

                logger.info("Driver initialized successfully.");
            } catch (MalformedURLException e) {
                logger.error("Invalid Appium Server URL", e);
                throw new RuntimeException("Failed to initialize driver", e);
            }
        }
    }

    public static AndroidDriver getDriver() {
        if (driver.get() == null) {
            throw new RuntimeException("Driver not initialized. Call initializeDriver() first.");
        }
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
            logger.info("Driver quit successfully.");
        }
    }
}
