package utilities;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.opera.OperaDriver;

public class Browsers extends Base {
    public static WebDriver initBrowser(String browserName) {
        if (browserName.equalsIgnoreCase("chrome")) {
            return initChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            return initFirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            return initEdgeDriver();
        } else if (browserName.equalsIgnoreCase("opera")) {
            return initOperaDriver();
        } else if (browserName.equalsIgnoreCase("internet explorer")) {
            return initInternetExplorerDriver();
        } else {
            throw new RuntimeException("Invalid browser name started");
        }
    }

    public static WebDriver initChromeDriver() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }

    public static WebDriver initFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        return new FirefoxDriver();
    }

    public static WebDriver initEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        return new EdgeDriver();
    }

    public static WebDriver initOperaDriver() {
        WebDriverManager.operadriver().setup();
        return new OperaDriver();
    }

    public static WebDriver initInternetExplorerDriver() {
        WebDriverManager.iedriver().setup();
        return new InternetExplorerDriver();
    }
}
