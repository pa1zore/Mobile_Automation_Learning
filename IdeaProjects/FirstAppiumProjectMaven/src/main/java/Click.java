import driverSession.CreateDriverSession;
import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.net.MalformedURLException;

public class Click {
    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        WebElement element = driver.findElement(AppiumBy.accessibilityId("Views"));
        driver.executeScript("mobile: clickGesture", ImmutableMap.of("elementId", ((RemoteWebElement)element).getId()));
    }
}
