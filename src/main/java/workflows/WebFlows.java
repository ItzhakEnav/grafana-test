package workflows;

import io.qameta.allure.Step;
import pageobjects.grafana.pages.ChangePasswordPage;
import pageobjects.grafana.pages.LoginPage;
import utilities.CommonOperations;

public class WebFlows extends CommonOperations {
    @Step("Login")
    public static void login(String userName, String password) {
        LoginPage.insertUserName(userName);
        LoginPage.insertPassword(password);
        LoginPage.clickOnLoginButton();
        ChangePasswordPage.clickOnSkip();
    }
}
