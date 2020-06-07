package pageobjects.grafana.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class GrafanaPicturesPage extends CommonOperations {
    @FindBy(how = How.CSS, using = "img[src='/avatar/46d229b033af06a191ff2267bca9ae56']")
    private WebElement imgAvatar;

    @FindBy(how = How.CSS, using = "img[src='public/img/grafana_icon.svg']")
    private WebElement imgGrafanaIcon;

    @Step("Get Avatar image")
    public static WebElement getAvatarImage() {
        return grafanaPictures.imgAvatar;
    }

    @Step("Get Grafana icon image")
    public static WebElement getGrafanaIconImage() {
        return grafanaPictures.imgGrafanaIcon;
    }
}
