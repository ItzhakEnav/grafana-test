package utilities;

import io.restassured.RestAssured;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.w3c.dom.Document;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;


public class CommonOperations extends Base {
    private final String WEB = "web";
    private final String API = "api";
    private final String MOBILE = "mobile";

    public static String getData(String nodeName) {
        DocumentBuilder dBuilder;
        Document doc = null;
        File fXmlFile = new File("./configuration/DataConfig.xml");
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        try {
            dBuilder = dbFactory.newDocumentBuilder();
            doc = dBuilder.parse(fXmlFile);
        } catch (Exception e) {
            System.out.println("Exception in reading XML file: " + e);
        }
        doc.getDocumentElement().normalize();

        return doc.getElementsByTagName(nodeName).item(0).getTextContent();
    }

    private void initWeb() {
        driver = Browsers.initBrowser(getData("BrowserName"));
        driver.manage().window().maximize();
        driver.navigate().to(getData("URL"));
        wait = new WebDriverWait(driver, 20);
        actions = new Actions(driver);
        ManagePages.init();
    }

    private void initMobile() {
    }

    private void initRestAPI() {
        RestAssured.baseURI = getData("URL_API");
        httpRequest = RestAssured
                .given()
                .auth()
                .preemptive()
                .basic(getData("UserName"), getData("Password"));
    }

    private void initPlatform(String platformName) {
        if (platformName.equalsIgnoreCase(WEB)) {
            initWeb();
        } else if (platformName.equalsIgnoreCase(MOBILE)) {
            initMobile();
        } else if (platformName.equalsIgnoreCase(API)) {
            initRestAPI();
        } else {
            throw new RuntimeException("Invalid platform name stated");
        }
    }

    @BeforeClass
    public void startSession() {
        initPlatform(getData("PlatformName"));
    }

    @AfterMethod
    public void afterMethod() {
        //driver.navigate().to(getData("URL"));
    }

    @AfterClass
    public void closeSession() {
        if (!getData("PlatformName").equalsIgnoreCase(API))
            driver.quit();
    }
}
