package pageobjects.grafana.pages;

import extensions.UIActions;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class ChangePasswordPage extends CommonOperations {
    @FindBy(how = How.NAME, using = "newPassword")
    private WebElement txtNewPassword;

    @FindBy(how = How.NAME, using = "confirmNew")
    private WebElement txtConfirmNewPassword;

    @FindBy(how = How.CLASS_NAME, using = "css-y3nv3e-button")
    private WebElement btnSubmit;

    @FindBy(how = How.CLASS_NAME, using = "css-1d9e5zy-button")
    private WebElement btnSkip;

    @Step("Insert new password")
    public static void insertNewPassword(String newPassword) {
        UIActions.sendKeys(grafanaChangePassword.txtNewPassword, newPassword);
    }

    @Step("Insert confirm new password")
    public static void insertConfirmNewPassword(String confirmNewPassword) {
        UIActions.sendKeys(grafanaChangePassword.txtConfirmNewPassword, confirmNewPassword);
    }

    @Step("Click on submit")
    public static void clickOnSubmit() {
        UIActions.click(grafanaChangePassword.btnSubmit);
    }

    @Step("Click on skip")
    public static void clickOnSkip() {
        UIActions.click(grafanaChangePassword.btnSkip);
    }
}
