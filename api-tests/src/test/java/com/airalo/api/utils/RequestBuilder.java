package com.airalo.api.utils;

import com.airalo.api.dto.OrderRequest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class RequestBuilder {

    private static final int REQUEST_DELAY_MS = 2000; // 2 seconds between requests

    public Response submitOrder(OrderRequest request) {
        return RetryHelper.executeWithDelay(() -> {
            RequestSpecification req = given()
                    .auth().oauth2(TokenGenerator.getAccessToken())
                    .baseUri(ConfigLoader.getProperty("base.url"))
                    .header("Accept", "application/json")
                    .multiPart("quantity", request.getQuantity())
                    .multiPart("package_id", request.getPackageId());

            if (request.getType() != null) {
                req.multiPart("type", request.getType());
            }

            if (request.getDescription() != null) {
                req.multiPart("description", request.getDescription());
            }

            if (request.getBrandSettingsName() != null) {
                req.multiPart("brand_settings_name", request.getBrandSettingsName());
            }

            if (request.getToEmail() != null) {
                req.multiPart("to_email", request.getToEmail());
                req.multiPart("sharing_option[]", request.getSharingOption());
            }

            return req.when()
                    .post(ConfigLoader.getProperty("submit.order.endpoint"));
        }, REQUEST_DELAY_MS);
    }

    public Response getESimDetail(String iccid, boolean isQueryParam) {
        return RetryHelper.executeWithDelay(() ->
                        given()
                                .header("Authorization", "Bearer " + TokenGenerator.getAccessToken())
                                .baseUri(ConfigLoader.getProperty("base.url"))
                                .contentType(ContentType.JSON)
                                .when()
                                .get(getEsimDetailsEndpoint(iccid, isQueryParam)),
                REQUEST_DELAY_MS
        );
    }

    private String getEsimDetailsEndpoint(String iccid, boolean isQueryParam) {
        String baseEndpoint = String.format(
                ConfigLoader.getProperty("get.esim.endpoint"),
                iccid
        );

        if (isQueryParam) {
            baseEndpoint = baseEndpoint + "?include=order,order.status,order.user,share";
        }
        System.out.println(baseEndpoint);
        return baseEndpoint;
    }
}
