package basic;

import com.google.common.collect.ImmutableMap;
import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.time.Duration;

public class DragAndDropGesture {
    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        By Element = AppiumBy.accessibilityId("Views");
        waitForElement(driver,Element);
      driver.findElement(Element).click();
        By DragAndDrop = AppiumBy.accessibilityId("Drag and Drop");
        waitForElement(driver,DragAndDrop);
        driver.findElement(DragAndDrop).click();
        By red =  AppiumBy.id("io.appium.android.apis:id/drag_dot_1");
        waitForElement(driver,red);
        WebElement RedDot1 =driver.findElement(red);
        driver.executeScript("mobile: dragGesture", ImmutableMap.of("elementId",((RemoteWebElement) RedDot1).getId(),"endX",649,"endY",662));

    }
    public static void waitForElement(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
}
