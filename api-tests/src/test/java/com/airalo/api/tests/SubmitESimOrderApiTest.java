package com.airalo.api.tests;

import com.airalo.api.dto.OrderRequest;
import com.airalo.api.utils.RequestBuilder;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.testng.annotations.Test;

import static org.hamcrest.CoreMatchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SubmitESimOrderApiTest extends BaseTest {

    //Test 1 - 200 submit successful order
    @Test
    public void submitOrderTest() {

        OrderRequest request =
                OrderRequest.builder()
                        .quantity(1)
                        .packageId("moshi-moshi-7days-1gb")
                        .build();

        Response response =
                new RequestBuilder().submitOrder(request);
        response
                .then()
                .assertThat().statusCode(200)
                .body("meta.message", equalTo("success"))
                .body(matchesJsonSchemaInClasspath("submit-order-schema.json"))
                .body("data.package_id", equalTo(request.getPackageId()))
                .body("data.quantity", equalTo(request.getQuantity()))
                .body("data.type", equalTo("sim"))
                .body("data.sims.size()", equalTo(request.getQuantity()))
                .body("data.id", notNullValue());
    }

    // Test 2 - 422 SIM quantity too large
    @Test
    public void submitOrderSimQuantityNotAvailableTest() {

        OrderRequest request =
                OrderRequest.builder()
                        .quantity(500)
                        .packageId("moshi-moshi-7days-1gb")
                        .build();

        Response response =
                new RequestBuilder().submitOrder(request);
        response.then()
                .assertThat().statusCode(422)
                .body("data.quantity", containsString("The quantity may not be greater than 50"))
                .body("meta.message", equalTo("the parameter is invalid"));

    }

    // Test 3 - 422 Invalid Brand Setting name
    @Test
    public void submitOrderBrandSettingDoesntExistTest() {
        OrderRequest request =
                OrderRequest.builder()
                        .quantity(5)
                        .packageId("moshi-moshi-7days-1gb")
                        .brandSettingsName("invalid-brand-name")
                        .build();

        Response response =
                new RequestBuilder().submitOrder(request);
        response
                .then()
                .assertThat().statusCode(422)
                .body("data.brand_settings_name", containsString("The selected brand settings name is invalid"))
                .body("meta.message", equalTo("the parameter is invalid"));


    }

}
