package helpers;

import org.testng.annotations.Test;
import pageobjects.grafana.pages.GrafanaPicturesPage;
import utilities.CommonOperations;
import utilities.HelperMethods;
import workflows.WebFlows;

public class VisualTesting extends CommonOperations {
    @Test
    public void createScreenShot() {
        WebFlows.login("admin", "admin");
        HelperMethods.takeElementScreenShot(GrafanaPicturesPage.getAvatarImage(), "GrafanaAvatar");
        HelperMethods.takeElementScreenShot(GrafanaPicturesPage.getGrafanaIconImage(), "GrafanaIcon");
    }
}
