package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
public static WebDriver driver;

public void launchBrowser(){
driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://example.com");
}

public void closeBrowser(){
driver.quit();
}
}
