package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class CreateMenuPage extends CommonOperations {
    @FindBy(how = How.CSS, using = "div.sidemenu__top > div:nth-child(2) > ul > li:nth-child(1)")
    private WebElement linkCreate;

    @FindBy(how = How.CSS, using = "div.sidemenu__top > div:nth-child(2) > ul > li:nth-child(2)")
    private WebElement linkDashboard;

    @FindBy(how = How.CSS, using = "div.sidemenu__top > div:nth-child(2) > ul > li:nth-child(3)")
    private WebElement linkFolder;

    @FindBy(how = How.CSS, using = "div.sidemenu__top > div:nth-child(2) > ul > li:nth-child(4)")
    private WebElement linkImport;
}
