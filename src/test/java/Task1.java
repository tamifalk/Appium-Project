package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Task1 {
    private static UiAutomator2Options androidOptions;
    private AndroidDriver mobileDriver;

    @BeforeAll
    public static void initializeCapabilities() {
        androidOptions = new UiAutomator2Options()
                .setDeviceName("emulator-5554")
                .setAutomationName("UiAutomator2")
                .setPlatformName("Android")
                .setPlatformVersion("15")
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .setNoReset(false)
                .setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void startSession() throws MalformedURLException {
        mobileDriver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), androidOptions);
    }

    @AfterEach
    public void endSession() {
        if (mobileDriver != null) {
            mobileDriver.quit();
        }
    }

    @Test
    @DisplayName("בדיקת פונקציונליות טיימר")
    public void executeTimerFlow() throws InterruptedException {
        ClockTimerPage clockTimer = new ClockTimerPage(mobileDriver);

        clockTimer.clickOnTimerTab();

        Assertions.assertTrue(clockTimer.checkPageLoaded(), "Error: Timer screen not found!");

        clockTimer.enterThirtyOneSeconds();

        String currentSetup = clockTimer.getCapturedTime();
        Assertions.assertEquals("00h 00m 31s", currentSetup, "The input digits are incorrect!");

        clockTimer.pressStart();

        Thread.sleep(30000);

        String remainingTime = clockTimer.getLiveCountdown();
        Assertions.assertEquals("1", remainingTime, "The remaining time is not updated as expected!");
    }
}