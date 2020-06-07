package workflows;

import extensions.APIActions;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import utilities.CommonOperations;

public class APIFlows extends CommonOperations {
    @Step("Get team from Grafana")
    public static String getTeamProperty(String jPath) {
        Response response = APIActions.get("/api/teams/search");
        return APIActions.extractFromJSON(response, jPath);
    }

    @Step("Create new Team in Grafana")
    public static void createTeam(String name, String email) {
        requestParams.put("name", name);
        requestParams.put("email", email);
        APIActions.post(requestParams, "/api/teams");
    }

    @Step("Update Team in Grafana")
    public static void updateTeam(String teamID,
                                  String name,
                                  String email) {
        requestParams.put("name", name);
        requestParams.put("email", email);
        APIActions.put(requestParams, "/api/teams/" + teamID);
    }

    @Step("Delete Team from Grafana")
    public static void deleteTeam(String teamID) {
        APIActions.delete("/api/teams/" + teamID);
    }
}
