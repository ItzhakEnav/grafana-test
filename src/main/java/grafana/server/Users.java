package grafana.server;

import extensions.APIActions;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import utilities.CommonOperations;

public class Users extends CommonOperations {
    private static final String SLASH = "/";
    private static final String ORGS = "/orgs";
    private static final String TEAMS = "/teams";
    private static final String SEARCH = "/search";
    private static final String USING = "/using/";
    private static final String PASSWORD = "/password";
    private static final String AUTH_TOKENS = "/auth-tokens";
    private static final String REVOKE_AUTH_TOKEN = "/revoke-auth-token";
    private static final String STARS_DASHBOARD = "/stars/dashboard/";
    private static final String LOOKUP_PATH = "/lookup?loginOrEmail=";
    private static final String BASE_USERS_PATH = "/api/users";

    @Step("Get all users")
    public static Response getAllUsers() {
        return APIActions.get(BASE_USERS_PATH);
    }

    @Step("Get user by id")
    public static Response getUserByID(String userId) {
        return APIActions.get(BASE_USERS_PATH + SLASH + userId);
    }

    @Step("Get user by name or email")
    public static Response getUserByUserNameOrEmail(String userNameOrEmail) {
        return APIActions.get(BASE_USERS_PATH + SLASH + userNameOrEmail);

    }

    @Step("Update user")
    public static Response updateUser(String userId,
                                      String name,
                                      String email,
                                      String login,
                                      String theme) {
        JSONObject UserParmters = new JSONObject();

        UserParmters.put(userId, 6);
        UserParmters.put(name, "abc");
        UserParmters.put(email, "abc@gmail.com");
        UserParmters.put(login, "acc");
        UserParmters.put(theme, "acd");

        return APIActions.put(UserParmters, BASE_USERS_PATH);
    }

    @Step("Get organizations for user")
    public static Response getOrganizationsForUser(String userID) {

    }

    @Step("Get teams for user")
    public static Response getTeamsForUser(String userId) {

    }

    @Step("Get actual user")
    public static Response getActualUser() {

    }

    @Step("Changes the password for the user")
    public static Response ChangePassword(String oldPassword, String newPassword) {

    }

    @Step("Switch user context for a specified user")
    public static Response SwitchUserContextForASpecifiedUser(String userID, String organizationId) {

    }

    @Step("Switch user context for signed in user")
    public static Response SwitchUserContextForSignedInUser(String organizationId) {

    }

    @Step("Get organizations of the actual user")
    public static Response getOrganizationsOfTheActualUser() {

    }

    @Step("Get teams that the actual User is member of")
    public static Response getTeamsThatTheActualUserIsMemberOf() {

    }

    @Step("Stars the given Dashboard for the actual user")
    public static Response StarADashboard(String dashboardId) {

    }

    @Step("Deletes the starring of the given Dashboard for the actual user")
    public static Response UnStarADashboard(String dashboardId) {

    }

    @Step("Get auth tokens of the actual user")
    public static Response getAuthTokensOfTheActualUser() {

    }

    @Step("Revoke an auth token of the actual user")
    public static Response revokeAnAuthTokenOfTheActualUser() {

    }
}
