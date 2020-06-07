package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class ServerAdminMenuPage extends CommonOperations {
    @FindBy(how = How.CSS, using = "div:nth-child(7) > ul > li:nth-child(1)")
    private WebElement linkServerAdmin;

    @FindBy(how = How.CSS, using = "div:nth-child(7) > ul > li:nth-child(2)")
    private WebElement linkUsers;

    @FindBy(how = How.CSS, using = "div:nth-child(7) > ul > li:nth-child(3)")
    private WebElement linkOrgs;

    @FindBy(how = How.CSS, using = "div:nth-child(7) > ul > li:nth-child(4)")
    private WebElement linkSettings;

    @FindBy(how = How.CSS, using = "div:nth-child(7) > ul > li:nth-child(5)")
    private WebElement linkStats;

    @FindBy(how = How.CSS, using = "div:nth-child(7) > ul > li:nth-child(6)")
    private WebElement linkUpgrade;
}
