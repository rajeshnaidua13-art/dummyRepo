package com.example.api.specs;

import com.example.api.config.ConfigManager;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;

public final class RequestSpecFactory {
    private static RequestSpecification jsonSpec;

    private RequestSpecFactory() {}

    public static RequestSpecification json() {
        if (jsonSpec == null) {
            jsonSpec = new RequestSpecBuilder()
                    .setBaseUri(ConfigManager.getBaseUrl())
                    .setRelaxedHTTPSValidation()
                    .setAccept("application/json")
                    .setContentType("application/json")
                    .addFilter(new AllureRestAssured())
                    .log(LogDetail.URI)
                    .log(LogDetail.METHOD)
                    .log(LogDetail.BODY)
                    .build();
        }
        return jsonSpec;
    }
}


