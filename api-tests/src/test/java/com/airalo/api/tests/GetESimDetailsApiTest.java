package com.airalo.api.tests;

import com.airalo.api.utils.RequestBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.*;

public class GetESimDetailsApiTest extends BaseTest {

    public static final String VALID_ICCID = "8900000677782371177"; //seed data or test data, should exist or be created as test setup
    public static final String INVALID_ICCID = "1234";

    //Test 1 - 200 success
    @Test
    public void getEsimDetails() {
        Response response = new RequestBuilder().getESimDetail(VALID_ICCID, false);
        response.then()
                .statusCode(200)
                .body("meta.message", equalTo("success"));
    }

    //Test 2 - 200 with query param
    @Test
    public void getEsimDetailsWithParam() {
        Response response = new RequestBuilder().getESimDetail(VALID_ICCID, true);
        response.then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("meta.message", equalTo("success"))
                .body("data.id", notNullValue())
                .body("data.iccid", notNullValue())
                .body("data.simable.package_id", equalTo("kallur-digital-7days-1gb"))
                .body("data.simable.quantity", greaterThan(0))
                .body("data.simable.type", equalTo("sim"));

    }

    //Test 2 - 404 invalid ICCID
    @Test
    public void getEsimDetailsWithInvalidIccid() {

        Response response = new RequestBuilder().getESimDetail(INVALID_ICCID, false);
        response.then()
                .statusCode(404)
                .contentType(ContentType.JSON)
                .body("meta.message", equalTo("resource not found"))
                .body("data", empty());

    }


}
