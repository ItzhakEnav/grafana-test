package pageobjects.grafana.menus;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class AvatarMenuPage extends CommonOperations {
    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(1) > ul > li:nth-child(4)")
    private WebElement linkAdmin;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(1) > ul > li:nth-child(3)")
    private WebElement linkSignOut;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(1) > ul > li:nth-child(2)")
    private WebElement linkChangePassword;

    @FindBy(how= How.CSS, using = "div.sidemenu__bottom > div:nth-child(1) > ul > li:nth-child(1)")
    private WebElement linkPreferences;
}
