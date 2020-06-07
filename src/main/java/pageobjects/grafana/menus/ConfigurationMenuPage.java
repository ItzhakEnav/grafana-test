package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class ConfigurationMenuPage extends CommonOperations {
    @FindBy(how = How.CSS, using = "div:nth-child(6) > ul > li:nth-child(1)")
    private WebElement linkConfiguration;

    @FindBy(how = How.CSS, using = "div:nth-child(6) > ul > li:nth-child(2)")
    private WebElement linkDataSources;

    @FindBy(how = How.CSS, using = "div:nth-child(6) > ul > li:nth-child(3)")
    private WebElement linkUsers;

    @FindBy(how = How.CSS, using = "div:nth-child(6) > ul > li:nth-child(4)")
    private WebElement linkTeams;

    @FindBy(how = How.CSS, using = "div:nth-child(6) > ul > li:nth-child(5)")
    private WebElement linkPlugins;

    @FindBy(how = How.CSS, using = "div:nth-child(6) > ul > li:nth-child(6)")
    private WebElement linkPreferences;

    @FindBy(how = How.CSS, using = "div:nth-child(6) > ul > li:nth-child(7)")
    private WebElement linkAPIKeys;
}
