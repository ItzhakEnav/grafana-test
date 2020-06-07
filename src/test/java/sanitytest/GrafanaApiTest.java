package sanitytest;

import extensions.Verifications;
import io.qameta.allure.Description;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOperations;
import workflows.APIFlows;

@Listeners(utilities.Listeners.class)
public class GrafanaApiTest extends CommonOperations {
    @Test(description = "test get")
    @Description("test api Get")
    public void getApiTest() {
//        Verifications.text(APIFlows.getTeamProperty("teams[0].name"), "RRR");
//        APIFlows.createTeam("AAA", "AAA@gmail.com");
        APIFlows.deleteTeam("5");
    }
}
