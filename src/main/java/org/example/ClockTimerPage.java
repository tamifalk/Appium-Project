package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class ClockTimerPage {
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc=\"Timer\"]")
    private WebElement timerNavigationTab;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.google.android.deskclock:id/timer_setup_digit_3\"]")
    private WebElement numThreeKey;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.google.android.deskclock:id/timer_setup_digit_1\"]")
    private WebElement numOneKey;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_time")
    private WebElement setupTimeLabel;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Start\"]")
    private WebElement startActionBtn;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_text")
    private WebElement countdownText;

    public ClockTimerPage(AndroidDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public void clickOnTimerTab() {
        timerNavigationTab.click();
    }

    public boolean checkPageLoaded() {
        return numOneKey.isDisplayed();
    }

    public void enterThirtyOneSeconds() {
        numThreeKey.click();
        numOneKey.click();
    }

    public String getCapturedTime() {
        return setupTimeLabel.getText();
    }

    public void pressStart() {
        startActionBtn.click();
    }

    public String getLiveCountdown() {
        return countdownText.getText();
    }
}
