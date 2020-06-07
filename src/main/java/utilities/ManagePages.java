package utilities;

import org.openqa.selenium.support.PageFactory;

public class ManagePages extends Base {
    public static void init() {
        grafanaLogin = PageFactory.initElements(driver, pageobjects.grafana.pages.LoginPage.class);
        grafanaChangePassword = PageFactory.initElements(driver, pageobjects.grafana.pages.ChangePasswordPage.class);
        grafanaPictures = PageFactory.initElements(driver, pageobjects.grafana.pages.GrafanaPicturesPage.class);
        grafanaLeftMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.LeftMenuPage.class);
        grafanaAlertingMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.AlertingMenuPage.class);
        grafanaAvatarMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.AvatarMenuPage.class);
        grafanaConfigurationMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.ConfigurationMenuPage.class);
        grafanaCreateMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.CreateMenuPage.class);
        grafanaDashboardsMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.DashboardsMenuPage.class);
        grafanaExploreMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.ExploreMenuPage.class);
        grafanaHelpMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.HelpMenuPage.class);
        grafanaSearchMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.SearchMenuPage.class);
        grafanaServerAdminMenu = PageFactory.initElements(driver, pageobjects.grafana.menus.ServerAdminMenuPage.class);
    }
}
