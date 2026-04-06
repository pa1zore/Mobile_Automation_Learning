package webView;

import driverSession.ChromeDriverSession;
import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumDriver;

import java.net.MalformedURLException;
import java.time.Duration;

public class AutomateChromeBrowser {
    public static void main(String[] args) throws MalformedURLException {
        AppiumDriver driver = ChromeDriverSession.initializeDriver("Android");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://tesla.com");
    }
}
