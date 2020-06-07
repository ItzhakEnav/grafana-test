package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class ExploreMenuPage extends CommonOperations {
    @FindBy(how = How.CSS, using = "div:nth-child(4) > ul > li")
    private WebElement linkExplore;
}
