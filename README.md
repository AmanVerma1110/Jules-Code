# Instagram Automation Project (Vivo X300 - Android)

This project provides a complete, production-ready Appium automation framework for Instagram on Android (specifically Vivo X300).

## 📱 Device & Environment Requirements

*   **Device:** Vivo X300 (Android)
*   **Automation Framework:** Appium 2.x
*   **Language:** Java
*   **Build Tool:** Maven
*   **Testing Framework:** TestNG
*   **Design Pattern:** Page Object Model (POM)
*   **Logging:** Log4j2
*   **Reporting:** Extent Reports (with screenshots on failure)
*   **Driver:** UiAutomator2

## ⚙️ Setup & Configuration

### Prerequisites

1.  **Java JDK**: Install JDK 11 or higher. Set `JAVA_HOME`.
2.  **Node.js**: Install Node.js (v14+).
3.  **Android Studio & SDK**:
    *   Install Android Studio.
    *   Install Android SDK Platform-Tools and Build-Tools.
    *   Set `ANDROID_HOME` environment variable.
    *   Add `$ANDROID_HOME/platform-tools` and `$ANDROID_HOME/tools` to your `PATH`.
4.  **Appium Server**:
    *   Install Appium via npm: `npm install -g appium`
    *   Install UiAutomator2 driver: `appium driver install uiautomator2`
5.  **Appium Inspector** (Optional): For inspecting UI elements.

### Device Setup (Vivo X300)

1.  Enable **Developer Options** by tapping Build Number 7 times in Settings > About Phone.
2.  Enable **USB Debugging** in Developer Options.
3.  Connect device via USB.
4.  Verify connection: `adb devices`. You should see your device ID.

## 🧱 Framework Structure

```
src/test/java
  ├── base
  │     └── BaseTest.java        # Test setup/teardown
  ├── pages
  │     ├── LoginPage.java       # Login page objects & actions
  │     ├── HomePage.java        # Home feed, Search page objects
  │     ├── ProfilePage.java     # Profile page objects
  ├── tests
  │     ├── LoginTest.java       # Login & Profile verification tests
  │     ├── PostLikeTest.java    # Feed interaction tests
  │     ├── FollowUserTest.java  # Search & Follow tests
  ├── utils
  │     ├── DriverManager.java   # Appium Driver management
  │     ├── ScreenshotUtil.java  # Screenshot capture utility
  │     ├── ReportManager.java   # Extent Reports configuration
  │     └── WaitUtils.java       # Explicit wait utilities
resources
  ├── log4j2.xml                 # Logging configuration
  └── extent-config.xml          # Report configuration
```

## 🧪 Test Execution

### Running Tests via Maven

To run all tests:
```bash
mvn clean test
```

To run a specific test suite (defined in `testng.xml`):
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### Reports

*   **Extent Reports**: Generated at `test-output/ExtentReport.html`.
*   **Screenshots**: Saved in `test-output/screenshots/` upon failure.
*   **Logs**: Console logs via Log4j2.

## 🛡️ Troubleshooting

*   **Appium Server Connection Refused**: Ensure Appium server is running (`appium` command) on port 4723.
*   **Device Not Found**: Check USB connection and `adb devices`. ensure USB Debugging is authorized on the phone.
*   **Element Not Found**:
    *   Instagram UI is dynamic. Inspect elements using Appium Inspector and update locators in `pages/*.java`.
    *   Increase implicit wait or explicit wait timeouts in `WaitUtils`.
*   **Permission Issues**: Ensure `noReset` is set to `true` in `DriverManager.java` if you want to keep login session, or `false` to start fresh.

## ⚠️ Notes

*   **Credentials**: Update `LoginTest.java` with valid test credentials.
*   **Selectors**: The locators provided are based on standard Android resource IDs for Instagram. They might change with app updates.
