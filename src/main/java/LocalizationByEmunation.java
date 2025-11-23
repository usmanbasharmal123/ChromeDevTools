import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v142.emulation.Emulation;

import java.util.HashMap;
import java.util.Map;

public class LocalizationByEmunation {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        ChromeDriver driver=new ChromeDriver();
        DevTools devTools=driver.getDevTools();
        devTools.createSession();
        Map  map=new HashMap();
        map.put("latitude",39.9);
        map.put("longitude",116.4);
        map.put("accuracy",1);
//        devTools.send(Emulation.setGeolocationOverride(40,3,50));
        driver.executeCdpCommand("Emulation.setGeolocationOverride",map);
        driver.get("https://www.netflix.com/");


    }
}
