import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v142.fetch.Fetch;
import org.openqa.selenium.devtools.v142.network.Network;
import org.openqa.selenium.devtools.v142.network.model.Request;
import org.openqa.selenium.devtools.v142.network.model.Response;

import java.util.Optional;

public class MockDataByFitch {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();

        ChromeDriver driver=new ChromeDriver();
        DevTools devTools=driver.getDevTools();
        devTools.createSession();
        devTools.send(Fetch.enable(Optional.empty(),Optional.empty()));
        devTools.addListener(Fetch.requestPaused(),request->{
            Request res = request.getRequest();
            if(res.getUrl().contains("shetty")){
                String newUrl = res.getUrl().replace("=shetty","=BadGuy");
            System.out.println("Requested new URL"+newUrl);
            devTools.send(
                    Fetch.continueRequest(request.getRequestId(),
                            Optional.of(newUrl),Optional.empty(),
                            Optional.empty(),
                            Optional.empty(),
                            Optional.empty()
                            ));
            }
            else {
                devTools.send(Fetch.continueRequest(request.getRequestId(),Optional.of(request.getRequest().getUrl()),Optional.empty(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty()));

            }
        });
//        devTools.addListener(Network.responseReceived(),response->{
//            Response res=response.getResponse();
//            System.out.println("Status"+res.getStatus());
//            System.out.println("Response URL "+res.getUrl());
//        });
        driver.get("https://rahulshettyacademy.com/angularAppdemo/");
//        driver.findElement(By.className("navbar-toggler")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector("button[routerlink*='library']")).click();


    }
}
