package pageobjects.grafana.pages;

import extensions.UIActions;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import utilities.CommonOperations;

public class LoginPage extends CommonOperations {
    @FindBy(how = How.NAME, using = "user")
    private WebElement txtUserName;

    @FindBy(how = How.NAME, using = "password")
    private WebElement txtPassword;

    @FindBy(how = How.CLASS_NAME, using = "css-y3nv3e-button")
    private WebElement btnLogin;

    @FindBy(how = How.CLASS_NAME, using = "css-144fu0y")
    private WebElement linkForgotPassword;

    @Step("Insert user name")
    public static void insertUserName(String userName) {
        UIActions.sendKeys(grafanaLogin.txtUserName, userName);
    }

    @Step("Insert password")
    public static void insertPassword(String password) {
        UIActions.sendKeys(grafanaLogin.txtPassword, password);
    }

    @Step("Click on Login button")
    public static void clickOnLoginButton() {
        UIActions.click(grafanaLogin.btnLogin);
    }

    @Step("Click on Forgot Password link")
    public static void clickOnForgotPassword() {
        UIActions.click(grafanaLogin.linkForgotPassword);
    }
}
