package basic;

import com.google.common.collect.ImmutableMap;
import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import java.net.MalformedURLException;

public class ZoomInZoomOut {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//android.widget.Button[@text=\"Skip\"]")).click();
        Thread.sleep(30000);
        driver.executeScript("mobile: pinchOpenGesture", ImmutableMap.of("left",200,"top",470,"width",600,"height",600,"percent",0.75));
    }
}
