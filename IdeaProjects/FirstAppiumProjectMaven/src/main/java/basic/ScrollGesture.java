package basic;

import com.google.common.collect.ImmutableMap;
import driverSession.CreateDriverSession;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import java.net.MalformedURLException;

public class ScrollGesture {
    public static void main(String[] args) throws MalformedURLException, InterruptedException {
        AppiumDriver driver = CreateDriverSession.initializeDriver("Android");

        driver.findElement(AppiumBy.accessibilityId("Views")).click();
        Thread.sleep(5000);
//        driver.findElement(AppiumBy.accessibilityId("Animation")).click();
        boolean canScrollMore = true;
        while (canScrollMore) {
            canScrollMore= (boolean)  driver.executeScript(
                "mobile: scrollGesture",
                ImmutableMap.of(
                        "left", 100,
                        "top", 100,
                        "width", 600,
                        "height", 600,
                        "direction", "down",
                        "percent", 1.0
                )
        );

            System.out.println(canScrollMore);
        }


//                driver.executeScript(
//                "mobile: scrollGesture",
//                ImmutableMap.of(
//                        "left", 100,
//                        "top", 100,
//                        "width", 600,
//                        "height", 600,
//                        "direction", "down",
//                        "percent", 1.0
//                )
//        );
    }
}
