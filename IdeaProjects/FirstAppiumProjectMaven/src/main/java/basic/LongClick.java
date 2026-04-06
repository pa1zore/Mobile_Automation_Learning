package basic;

import com.google.common.collect.ImmutableMap;
import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;

public class LongClick {

    public static void main(String[] args) throws MalformedURLException {

        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        By views = AppiumBy.accessibilityId("Views");
        By dragAndDrop = AppiumBy.accessibilityId("Drag and Drop");
        By firstRedDot = AppiumBy.id("io.appium.android.apis:id/drag_dot_1");

// Click Views
        waitAndClick(driver, views);
        System.out.println("Views clicked");

// Wait for Drag and Drop to be PRESENT & CLICKABLE
        waitAndClick(driver, dragAndDrop);
        System.out.println("Drag and Drop clicked");

// Now find red dot (screen already opened)
        WebElement redDot = waitForElement(driver, firstRedDot);

// Long click
//        driver.executeScript(
//                "mobile: longClickGesture",
//                ImmutableMap.of(
//                        "elementId", ((RemoteWebElement) redDot).getId(),
//                        "duration", 1000
//                )
//        );

        driver.executeScript("mobile: longClickGesture", ImmutableMap.of("x",217,"y",559,"duration",1000));
    }

    // ✅ Proper utility
    public static void waitAndClick(WebDriver driver, By element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }
    public static WebElement waitForElement(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
}
