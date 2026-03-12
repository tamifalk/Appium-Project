package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Task2 {
    private static UiAutomator2Options settingsOptions;
    private AndroidDriver settingsDriver;

    @BeforeAll
    public static void configureCapabilities() {
        settingsOptions = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setAutomationName("UiAutomator2")
                .setPlatformName("Android")
                .setPlatformVersion("15")
                .setAppPackage("com.android.settings")
                .setAppActivity("com.android.settings.Settings")
                .setNoReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void startAppSession() throws MalformedURLException {
        settingsDriver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), settingsOptions);
    }

    @AfterEach
    public void stopAppSession() {
        if (settingsDriver != null) {
            settingsDriver.quit();
        }
    }

    @Test
    public void verifySettingsNavigation() {
        SettingPage settingsPage = new SettingPage(settingsDriver);
        settingsPage.scrollToAndClickSystem();
        Assertions.assertTrue(settingsPage.isSystemMenuVisible(), "שגיאה: דף ה-System לא נטען כראוי");
        settingsPage.selectKeyboard();
        Assertions.assertTrue(settingsPage.isKeyboardScreenLoaded(), "שגיאה: דף ה-Keyboard לא נטען כראוי");
    }
}