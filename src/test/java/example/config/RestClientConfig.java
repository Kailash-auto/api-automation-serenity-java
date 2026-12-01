package example.config;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;


public final class RestClientConfig {

    private RestClientConfig() {
    }

    public static void configure() {
        RestAssuredConfig config = RestAssured.config()
                .logConfig(
                        LogConfig.logConfig()
                                .blacklistHeader("x-access-token")
                                .blacklistHeader("Authorization")
                );
        RestAssured.config = config;
    }
    }