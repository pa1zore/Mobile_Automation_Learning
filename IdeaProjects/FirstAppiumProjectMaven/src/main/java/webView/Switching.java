package webView;

import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;
import java.util.Set;

public class Switching {
    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");

        // 1. FIX: Wait for "Views" before clicking.
        // This is where your code was crashing before!
        By viewsLocator = AppiumBy.accessibilityId("Views");
        waitForElement(driver, viewsLocator).click();

        // 2. Wait for the next screen to load (Animation is a good anchor)
        By animationLocator = AppiumBy.accessibilityId("Animation");
        waitForElement(driver, animationLocator);

        // 3. Scroll to WebView2
        // Note: The scroll command returns the element, so we can click it directly
        WebElement webView2 = driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().description(\"WebView\"))"
        ));

        // 4. Click WebView2
        By webView2Locator = AppiumBy.accessibilityId("WebView");
        WebElement webView2Element = waitForElement(driver, webView2Locator);

// 4. Click it
        webView2Element.click();

        // 5. Wait for the WebView content to load
        // Using a more robust XPath for the WebView text
        By textLocator = AppiumBy.xpath("//android.webkit.WebView//android.widget.TextView");
        WebElement resultText = waitForElement(driver, textLocator);

        System.out.println("Text found in WebView: " + resultText.getText());

        Set<String> contextHandle=((AndroidDriver) driver).getContextHandles();
        for (String context : contextHandle) {
            System.out.println("Context handle: " + context);
        }
        System.out.println(((AndroidDriver) driver).context("WEBVIEW"));;
        System.out.println(driver.findElement(new By.ByCssSelector("#i\\ am\\ a\\ link")).getText());
        System.out.println(driver.findElement(new By.ByCssSelector("#i_am_a_textbox")).getText());
    }

    public static WebElement waitForElement(WebDriver driver, By locator) {
        // Increased to 20 seconds for Real Devices/Android 15 stability
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
}