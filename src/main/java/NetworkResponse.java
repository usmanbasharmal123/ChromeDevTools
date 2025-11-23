import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v142.emulation.Emulation;
import org.openqa.selenium.devtools.v142.fetch.model.AuthChallengeResponse;
import org.openqa.selenium.devtools.v142.network.Network;
import org.openqa.selenium.devtools.v142.network.model.Request;
import org.openqa.selenium.devtools.v142.network.model.Response;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class NetworkResponse {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        ChromeDriver driver=new ChromeDriver();
        DevTools devTools=driver.getDevTools();
        devTools.createSession();
        devTools.send(Network.enable(Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty()));
      devTools.addListener(Network.requestWillBeSent(),response->{
          Request res = response.getRequest();
          System.out.println("Requested URL"+res.getUrl());
      });
       devTools.addListener(Network.responseReceived(),response->{
      Response res=response.getResponse();
          System.out.println("Status"+res.getStatus());
           System.out.println("Response URL "+res.getUrl());
       });
        driver.get("https://www.netflix.com/");
        driver.findElement(By.cssSelector("button[class*='ea2wixt2']")).click();


    }
}
