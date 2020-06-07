package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class HelpMenuPage extends CommonOperations {
    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(2) > ul > li:nth-child(6)")
    private WebElement linkHelp;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(2) > ul > li:nth-child(5)")
    private WebElement linkKeyboardShortcuts;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(2) > ul > li:nth-child(4)")
    private WebElement linkCommunity;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(2) > ul > li:nth-child(3)")
    private WebElement linkSupport;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(2) > ul > li:nth-child(2)")
    private WebElement linkDocumentation;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(2) > ul > li:nth-child(1)")
    private WebElement txtGrafanaVersion;
}
