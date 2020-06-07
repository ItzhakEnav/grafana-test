package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class DashboardsMenuPage extends CommonOperations {
    @FindBy(how = How.CSS, using = "div:nth-child(3) > ul > li:nth-child(1)")
    private WebElement linkDashboards;

    @FindBy(how = How.CSS, using = "div:nth-child(3) > ul > li:nth-child(2)")
    private WebElement linkHome;

    @FindBy(how = How.CSS, using = "div:nth-child(3) > ul > li:nth-child(4)")
    private WebElement linkManage;

    @FindBy(how = How.CSS, using = "div:nth-child(3) > ul > li:nth-child(5)")
    private WebElement linkPlaylists;

    @FindBy(how = How.CSS, using = "div:nth-child(3) > ul > li:nth-child(6)")
    private WebElement linkSnapshots;
}
