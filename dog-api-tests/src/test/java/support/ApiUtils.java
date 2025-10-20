package support;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiUtils {
    private static final String BASE_URL = "https://dog.ceo/api";

    public static Response get(String endpoint) {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }
}
