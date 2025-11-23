import com.google.common.collect.ImmutableMap;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.bidi.emulation.Emulation;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ExecuteCdpCommand {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        DevTools devTools=driver.getDevTools();
        devTools.createSession();
        Map map=new HashMap();
        map.put("width",375);
        map.put("height",812);
        map.put("deviceScaleFactor",50);
        map.put("mobile",true);


        driver.executeCdpCommand("Emulation.setDeviceMetricsOverride",map);
        driver.get("https://rahulshettyacademy.com/angularAppdemo");
        driver.findElement(By.className("navbar-toggler")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[@routerlink='/library']")).click();
        System.out.println("Page title: " + driver.getTitle());
    }
}
