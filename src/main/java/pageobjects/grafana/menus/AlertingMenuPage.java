package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class AlertingMenuPage extends CommonOperations {
    @FindBy(how = How.CSS, using = "div:nth-child(5) > ul > li:nth-child(1)")
    private WebElement linkAlerting;

    @FindBy(how = How.CSS, using = "div:nth-child(5) > ul > li:nth-child(2)")
    private WebElement linkAlertRules;

    @FindBy(how = How.CSS, using = "div:nth-child(5) > ul > li:nth-child(3)")
    private WebElement linkNotificationChannels;
}
