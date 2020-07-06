package sanitytest;

import extensions.Verifications;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utilities.CommonOperations;
import workflows.WebFlows;

@Listeners(utilities.Listeners.class)
public class ExampleTest extends CommonOperations {
    @Test(description = "Test 01: Example test")
    @Description("Test 01: test example")
    public void testExample() {
        Response response = grafana.server.Users.getUserByUserNameOrEmail("admin");
        System.out.println(response.getStatusCode());
        System.out.println(response.getBody().asString());

        workflows.APIFlows.updateTeam(2,"aaa"," aaa@gmail.com");
    }

    @Test(description = "Test: Verify Avatar")
    @Description("Test Verify Avatar")
    public void testVerifyAvatar() {
        Verifications.visualElement(grafanaPictures.getAvatarImage(), "GrafanaAvatar_0.0.1");
    }
}
