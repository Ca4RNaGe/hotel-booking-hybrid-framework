package com.hotelbooking.api;

import com.hotelbooking.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.EncoderConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * Shared RestAssured specification builder for all API clients.
 */
public abstract class BaseApiClient {
    private static final RestAssuredConfig CONFIG = RestAssuredConfig.config()
            .encoderConfig(EncoderConfig.encoderConfig()
                    .appendDefaultContentCharsetToContentTypeIfUndefined(false));

    protected RequestSpecification baseSpec() {
        return new RequestSpecBuilder()
                .setConfig(CONFIG)
                .setBaseUri(ConfigManager.getApiBaseUrl())
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .build();
    }

    protected RequestSpecification givenBase() {
        return RestAssured.given().spec(baseSpec());
    }

    protected RequestSpecification givenAuth(String token) {
        return givenBase().cookie("token", token);
    }
}
