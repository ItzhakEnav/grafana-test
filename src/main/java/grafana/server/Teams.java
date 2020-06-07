package grafana.server;

import extensions.APIActions;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import utilities.CommonOperations;

public class Teams extends CommonOperations {
    private static final String SEARCH = "/search";
    private static final String MEMBERS = "/members";
    private static final String PREFERENCES = "/preferences";
    private static final String BASE_TEAMS_PATH = "/api/teams";
    private static final String SLASH = "/";

    @Step("Get all teams")
    public static Response getAllTeams() {
        return APIActions.get(BASE_TEAMS_PATH + SEARCH);
    }

    @Step("Get team by id")
    public static Response getTeamByID(String teamID) {
        return APIActions.get(BASE_TEAMS_PATH + SLASH + teamID);
    }

    @Step("Create a new team")
    public static Response createTeam(String teamName, String teamEmail) {
        JSONObject teamParams = new JSONObject();
        teamParams.put("name", teamName);
        teamParams.put("email", teamEmail);
        return APIActions.post(teamParams, BASE_TEAMS_PATH);
    }

    @Step("Update team")
    public static Response updateTeam(String teamID, String teamName, String teamEmail) {
        JSONObject teamParams = new JSONObject();
        teamParams.put("name", teamName);
        teamParams.put("email", teamEmail);
        return APIActions.put(teamParams, BASE_TEAMS_PATH + SLASH + teamID);
    }

    @Step("Delete team by id")
    public static Response deleteTeamByID(String teamID) {
        return APIActions.delete(BASE_TEAMS_PATH + SLASH + teamID);
    }

    @Step("Get team members")
    public static Response getTeamMembers(String teamID) {
        return APIActions.get(BASE_TEAMS_PATH + SLASH + teamID + MEMBERS);
    }

    @Step("Add a team member")
    public static Response addTeamMember(String userID, String teamID) {
        JSONObject teamMemberParams = new JSONObject();
        teamMemberParams.put("userId", userID);
        return APIActions.post(teamMemberParams, BASE_TEAMS_PATH + SLASH + teamID + MEMBERS);
    }

    @Step("Delete member from team")
    public static Response deleteMemberFromTeam(String userID, String teamID) {
        return APIActions.delete(BASE_TEAMS_PATH + SLASH + teamID + MEMBERS + SLASH + userID);
    }

    @Step("Get team preferences")
    public static Response getTeamPreferences(String teamID) {
        return APIActions.get(BASE_TEAMS_PATH + SLASH + teamID + PREFERENCES);
    }

    @Step("Update team preferences")
    public static Response updateTeamPreferences(String teamID, String theme, String homeDashboardId, String timezone) {
        JSONObject teamPreferencesParams = new JSONObject();
        teamPreferencesParams.put("theme", theme);
        teamPreferencesParams.put("homeDashboardId", homeDashboardId);
        teamPreferencesParams.put("timezone", timezone);
        return APIActions.put(teamPreferencesParams, BASE_TEAMS_PATH + SLASH + teamID + PREFERENCES);
    }
}
