package extensions;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import utilities.CommonOperations;

public class APIActions extends CommonOperations {
    @Step("Get data from server")
    public static Response get(String paramValues) {
        response = httpRequest.get(paramValues);
        return response;
    }

    @Step("Post data to server")
    public static Response post(JSONObject params, String resource) {
        httpRequest.header("Content-Type", "application/json");
        httpRequest.body(params.toJSONString());
        response = httpRequest.post(resource);
        return response;
    }

    @Step("Update data in server")
    public static Response put(JSONObject params, String resource) {
        httpRequest.header("Content-Type", "application/json");
        httpRequest.body(params.toJSONString());
        response = httpRequest.put(resource);
        return response;
    }

    @Step("Delete data from server")
    public static Response delete(String resource) {
        response = httpRequest.delete(resource);
        return response;
    }

    @Step("Extract value from JSON Format")
    public static String extractFromJSON(Response response, String path) {
        jp = response.jsonPath();
        return jp.get(path).toString();
    }
}
