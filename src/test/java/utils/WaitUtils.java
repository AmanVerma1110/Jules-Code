package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public WaitUtils(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickability(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForInvisibility(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void clickWithRetry(By locator) {
        clickWithRetry(locator, 3);
    }

    public void clickWithRetry(By locator, int retries) {
        int attempts = 0;
        while (attempts < retries) {
            try {
                waitForClickability(locator).click();
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                // Log retry attempt if needed
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }
            attempts++;
        }
        throw new RuntimeException("Failed to click element after " + retries + " attempts: " + locator);
    }
}
