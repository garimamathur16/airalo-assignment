package com.airalo.api.utils;

import io.restassured.response.Response;
import lombok.Getter;
import lombok.Setter;

import static io.restassured.RestAssured.given;

public class TokenGenerator {
    @Setter
    @Getter
    private static String accessToken;

    private TokenGenerator() {
        // Private constructor to prevent instantiation
    }

    public static void generateAndStoreAccessToken() {
            // Only fetch if not already stored
            if (getAccessToken() == null) {
                Response response =
                        given()
                                .header("Accept","application/json")
                                .formParam("client_id", ConfigLoader.getProperty("client.id"))
                                .formParam("client_secret", ConfigLoader.getProperty("client.secret"))
                                .formParam("grant_type", "client_credentials")
                                .when()
                                .post(ConfigLoader.getProperty("base.url") + ConfigLoader.getProperty("auth.token.endpoint"))
                                .then()
                                .statusCode(200)
                                .extract()
                                .response();

                String token = response.jsonPath().getString("data.access_token");
                setAccessToken(token);
                System.out.println("Access token generated and stored.");
            }
        }

}
