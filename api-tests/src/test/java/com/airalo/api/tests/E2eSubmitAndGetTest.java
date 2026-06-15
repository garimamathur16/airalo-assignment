package com.airalo.api.tests;

import com.airalo.api.dto.OrderRequest;
import com.airalo.api.utils.RequestBuilder;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

public class E2eSubmitAndGetTest extends BaseTest {

    // Assignment task - submit order with quantity 6 and packageId "moshi-moshi-7days-1gb"
    @Test
    public void submitOrderGetAllEsims() throws InterruptedException {

        // submit order
        OrderRequest request = OrderRequest.builder()
                .quantity(6)
                .packageId("moshi-moshi-7days-1gb")
                .build();

        Response submitOrderResponse = new RequestBuilder().submitOrder(request);

        submitOrderResponse.then()
                .statusCode(200)
                .body("meta.message", equalTo("success"))
                .body("data.package_id", equalTo(request.getPackageId()))
                .body("data.quantity", equalTo(request.getQuantity()))
                .body("data.type", equalTo("sim"))
                .body("data.sims.size()", equalTo(request.getQuantity()));


        // extract the details from response
        String packageId = submitOrderResponse.jsonPath().getString("data.package_id");
        Integer quantity = submitOrderResponse.jsonPath().getInt("data.quantity");
        String type = submitOrderResponse.jsonPath().getString("data.type");
        String validity = submitOrderResponse.jsonPath().getString("data.validity");
        String packData = submitOrderResponse.jsonPath().getString("data.data");

        List<String> iccids = submitOrderResponse.jsonPath()
                .getList("data.sims.iccid");

        //validate the details for each sim is present
        Assert.assertEquals(iccids.size(), request.getQuantity());

        //validate each sim detail
        for (String iccid : iccids) {
            System.out.println("Checking iccid :" + iccid);

            Response getSimResponse =
                    new RequestBuilder().getESimDetail(iccid, true);

            getSimResponse.then()
                    .statusCode(200)
                    .body("data.iccid", equalTo(iccid))
                    .body("meta.message", equalTo("success"))
                    .body("data.id", notNullValue())
                    .body("data.iccid", equalTo(iccid))
                    .body("data.qrcode", notNullValue())
                    .body("data.qrcode_url", notNullValue())
                    .body("data.apn_type", notNullValue())
                    .body("data.simable.package_id", equalTo(packageId))
                    .body("data.simable.quantity", equalTo(quantity))
                    .body("data.simable.type", equalTo(type))
                    .body("data.simable.validity", equalTo(validity))
                    .body("data.simable.data", equalTo(packData));

            System.out.println("Validated eSIM ICCID : " + iccid + " details successfully.");
        }
    }
}
