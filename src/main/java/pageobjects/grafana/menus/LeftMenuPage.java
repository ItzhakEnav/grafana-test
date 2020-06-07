package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class LeftMenuPage extends CommonOperations {
    @FindBy(how= How.CLASS_NAME, using = "sidemenu__logo")
    private WebElement elementGrafanaLogo;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(1)")
    private WebElement linkSearch;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(2)")
    private WebElement linkCreate;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(3)")
    private WebElement linkDashboards;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(4)")
    private WebElement linkExplore;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(5)")
    private WebElement linkAlerting;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(6)")
    private WebElement linkConfiguration;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(7)")
    private WebElement linkServerAdmin;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(8)")
    private WebElement linkAvatar;

    @FindBy(how= How.CSS, using = "sidemenu > div.sidemenu__top > div:nth-child(9)")
    private WebElement linkHelp;
}
