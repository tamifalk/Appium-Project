package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SettingPage {

    @AndroidFindBy(xpath="//android.widget.FrameLayout[@content-desc=\"System\"]")
    private WebElement systemHeader;

    @AndroidFindBy(xpath="//android.widget.FrameLayout[@content-desc=\"Keyboard\"]")
    private WebElement keyboardHeader;

    @AndroidFindBy(xpath="//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.android.settings:id/recycler_view\"]/android.widget.LinearLayout[2]/android.widget.RelativeLayout")
    private WebElement keyboardOptionBtn;

    private final AndroidDriver androidDriver;

    public SettingPage(AndroidDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
        this.androidDriver = driver;
    }

    public void scrollToAndClickSystem() {
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView("
                + "new UiSelector().text(\"" + Setting.SYSTEM.getDisplayName() + "\"));";

        WebElement targetElement = androidDriver.findElement(AppiumBy.androidUIAutomator(scrollCommand));
        targetElement.click();
    }

    public boolean isSystemMenuVisible() {
        return systemHeader.isDisplayed(); //
    }

    public void selectKeyboard() {
        keyboardOptionBtn.click(); //
    }

    public boolean isKeyboardScreenLoaded() {
        return keyboardHeader.isDisplayed(); //
    }
}