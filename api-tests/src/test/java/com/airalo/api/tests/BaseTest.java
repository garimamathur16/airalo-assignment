package com.airalo.api.tests;

import com.airalo.api.utils.TokenGenerator;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite
    public void setupSuite() {
        System.out.println("Generating access token");
        TokenGenerator.generateAndStoreAccessToken();
    }
}
