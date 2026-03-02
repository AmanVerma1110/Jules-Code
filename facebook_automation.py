"""
Facebook Automation Script

This script automates the official Facebook Android application on a Vivo X300 device
using Appium (W3C standard) and the UiAutomator2 driver.
"""

from appium import webdriver
from appium.options.android import UiAutomator2Options
from appium.webdriver.common.appiumby import AppiumBy
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.common.exceptions import TimeoutException


def main():
    # --- DRIVER INITIALIZATION ---
    # Set up the W3C standard desired capabilities using UiAutomator2Options
    options = UiAutomator2Options()
    options.platform_name = 'Android'
    options.platform_version = '16'  # Target Android 16 / OriginOS
    options.device_name = 'Vivo X300'
    options.automation_name = 'UiAutomator2'
    options.app_package = 'com.facebook.katana'  # Official Facebook app package
    options.app_activity = '.LoginActivity'      # Main entry point for Facebook

    print("Initializing Appium W3C driver...")
    # Initialize the Appium W3C driver. (Make sure Appium server is running at this URL)
    driver = webdriver.Remote('http://127.0.0.1:4723', options=options)

    # Use WebDriverWait for explicit waits. Do not use hardcoded time.sleep()
    wait = WebDriverWait(driver, 20)
    short_wait = WebDriverWait(driver, 5)

    try:
        # --- LOGIN FLOW ---
        print("Executing Login Flow...")

        # Wait for the email/phone field to be present and enter dummy credentials
        # We use ACCESSIBILITY_ID where possible, or fall back to robust UIAUTOMATOR selectors.
        try:
            email_field = wait.until(
                EC.presence_of_element_located((AppiumBy.ACCESSIBILITY_ID, "Username input field"))
            )
        except TimeoutException:
            # Fallback if Accessibility ID isn't exactly matching
            email_field = wait.until(
                EC.presence_of_element_located((AppiumBy.ANDROID_UIAUTOMATOR, 'new UiSelector().descriptionContains("Username")'))
            )
        email_field.clear()
        email_field.send_keys("dummy_user@example.com")

        # Wait for the password field to be present and enter the password
        try:
            password_field = wait.until(
                EC.presence_of_element_located((AppiumBy.ACCESSIBILITY_ID, "Password input field"))
            )
        except TimeoutException:
            password_field = wait.until(
                EC.presence_of_element_located((AppiumBy.ANDROID_UIAUTOMATOR, 'new UiSelector().descriptionContains("Password")'))
            )
        password_field.clear()
        password_field.send_keys("DummyPassword123!")

        # Wait for the Login button to be clickable and click it
        login_button = wait.until(
            EC.element_to_be_clickable((AppiumBy.ANDROID_UIAUTOMATOR, 'new UiSelector().text("Log In")'))
        )
        login_button.click()
        print("Clicked login button.")

        # --- POPUP HANDLING ---
        print("Checking for Post-Login Popups...")

        # Post-login screens are dynamic (Save Password, Allow Notifications, Find Friends, etc.)
        # We use a single regex selector to handle common dismiss texts.

        # We check for popups 3 times to account for chained popups.
        for _ in range(3):
            try:
                # Locate popup button by text using regex matching
                locator = (AppiumBy.ANDROID_UIAUTOMATOR, 'new UiSelector().textMatches("(?i)(Not Now|Deny|Skip|Cancel|No Thanks|Allow)")')
                popup_button = short_wait.until(EC.element_to_be_clickable(locator))
                popup_button.click()
                print("Handled a popup.")
            except TimeoutException:
                # The specific popup did not appear, which is normal. We break since there are no more popups.
                break

        print("Finished handling popups. Proceeding to main feed.")

        # --- POST CREATION ---
        print("Navigating to Post Creation...")

        # Wait for the News Feed and locate the "What's on your mind?" text box
        whats_on_your_mind = wait.until(
            EC.element_to_be_clickable((AppiumBy.ANDROID_UIAUTOMATOR, 'new UiSelector().textContains("What\'s on your mind")'))
        )
        whats_on_your_mind.click()

        # --- SHARE POST ---
        print("Drafting and Sharing Post...")

        # The text input field on the actual post creation screen might have a different identifier
        # We wait for a text field that allows input
        post_input_field = wait.until(
            EC.presence_of_element_located((AppiumBy.ANDROID_UIAUTOMATOR, 'new UiSelector().className("android.widget.EditText")'))
        )
        post_input_field.send_keys("Hello world! This is a test post generated via Appium automation on Vivo X300.")

        # Locate and tap the "Post" or "Share" button to publish it
        post_button = wait.until(
            EC.element_to_be_clickable((AppiumBy.ANDROID_UIAUTOMATOR, 'new UiSelector().textMatches("(?i)(Post|Share)")'))
        )
        post_button.click()
        print("Post published successfully.")

    except Exception as e:
        print(f"An error occurred during execution: {e}")

    finally:
        # Ensure the driver quits gracefully and cleans up the session
        print("Quitting driver and closing session...")
        driver.quit()


if __name__ == "__main__":
    main()
