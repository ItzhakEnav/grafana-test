package utilities;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

public class Base {
    // Driver
    public static WebDriver driver;

    // Wait
    public static WebDriverWait wait;

    // Actions
    public static Actions actions;

    // Screen Shots
    public static Screenshot imageScreenShot;
    public static ImageDiffer imgDiff = new ImageDiffer();
    public static ImageDiff diff;

    // Rest Assured
    public static RequestSpecification httpRequest;
    public static Response response;
    public static JSONObject requestParams = new JSONObject();
    public static JsonPath jp;

    // Page Objects
    public static pageobjects.grafana.pages.LoginPage grafanaLogin;
    public static pageobjects.grafana.pages.ChangePasswordPage grafanaChangePassword;
    public static pageobjects.grafana.pages.GrafanaPicturesPage grafanaPictures;
    public static pageobjects.grafana.menus.LeftMenuPage grafanaLeftMenu;
    public static pageobjects.grafana.menus.AlertingMenuPage grafanaAlertingMenu;
    public static pageobjects.grafana.menus.CreateMenuPage grafanaCreateMenu;
    public static pageobjects.grafana.menus.AvatarMenuPage grafanaAvatarMenu;
    public static pageobjects.grafana.menus.ConfigurationMenuPage grafanaConfigurationMenu;
    public static pageobjects.grafana.menus.ServerAdminMenuPage grafanaServerAdminMenu;
    public static pageobjects.grafana.menus.HelpMenuPage grafanaHelpMenu;
    public static pageobjects.grafana.menus.ExploreMenuPage grafanaExploreMenu;
    public static pageobjects.grafana.menus.DashboardsMenuPage grafanaDashboardsMenu;
    public static pageobjects.grafana.menus.SearchMenuPage grafanaSearchMenu;
}
