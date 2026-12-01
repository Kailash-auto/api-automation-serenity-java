package example.common;

import com.google.common.io.Resources;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.rest.SerenityRest;

import java.net.URL;
import java.util.logging.Logger;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import org.apache.commons.io.Charsets;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

import static org.hamcrest.Matchers.equalTo;

public class ResponseValidationLibrary {

    private static final Logger LOGGER = Logger.getLogger(ResponseValidationLibrary.class.getName());

    @Steps(shared = true)
    private ResponseValidationLibrary ResponseValidationLibrary;

    private String customerId;

    private String errorCodeKey = "error.code";
    private String bodyErrorCode = "body.errors[0].code";
    private String bodyErrorMessage = "body.errors[0].message";

    private String errorsMessageKey = "errors.message";
    private String datafieldkey = "data";
    private String message = "message";
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();


    @Step("Assert http response code is {0}")
    public Response assertResponseCode(final Integer responseCode) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.statusCode(responseCode);
        return response;
    }

    @Step("Assert Error code is : {0}")
    public Response assertErrorCode(final String string) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body(errorCodeKey, equalTo(string));
        return response;
    }

    @Step("Assert Error Message is : {0}")
    public Response assertErrorMessageEquals(final String errorMessage) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body(errorsMessageKey, equalTo(errorMessage));
        return response;
    }

    @Step("Assert Exception Message")
    public Response assertExceptionMessageEquals(final String errorMessage) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body(message, equalTo(errorMessage));
        return response;
    }

    @Step("Assert Exception Message Contains")
    public Response assertExceptionMessageContains(final String errorMessage) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body(message, containsString(errorMessage));
        return response;
    }

    @Step("Assert Error Message contains : {0}")
    public Response assertErrorMessageContains(final String errorMessage) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body(errorsMessageKey, containsString(errorMessage));
        return response;
    }

    @Step("Assert Error Message contains : {0}")
    public Response assertErrorMessageContains2(final String errorMessage) {
        Response response = SerenityRest.lastResponse();
        if (response == null) {
            throw new IllegalStateException("No REST response found in SerenityRest.lastResponse()");
        }
        response.then()
                .assertThat()
                .body(errorsMessageKey, notNullValue())
                .body(errorsMessageKey, containsString(errorMessage));
        return response;
    }

    @Step("Assert Response Schema")
    public Response assertResponseSchema(final String schemaPath) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body(matchesJsonSchemaInClasspath(schemaPath));
        return response;
    }

    @Step("Assert Response Schema: {0}")
    public Response assertResponseSchema2(final String schemaPath) {
        String cleanPath = schemaPath.startsWith("/") ? schemaPath.substring(1) : schemaPath;
        if (Thread.currentThread().getContextClassLoader().getResource(cleanPath) == null) {
            throw new IllegalArgumentException("JSON schema not found on classpath: " + cleanPath);
        }
        Response response = SerenityRest.lastResponse();
        response.then().assertThat().body(matchesJsonSchemaInClasspath(cleanPath));
        return response;
    }

    @Step("Assert Error Message has : {0},{1},... {n}")
    public Response assertMultipleErrorMessage(final String... errorMessages) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body("errors.message", hasItems(errorMessages));
        return response;
    }



    @Step("Assert data field '{0}' equals '{1}'")
    public Response assertDataFieldEquals(final String fieldName, final Object expectedValue) {
        Response response = SerenityRest.lastResponse();

        String jsonPath = "data." + fieldName;
        response.then()
                .assertThat()
                .body(jsonPath, equalTo(expectedValue));
        return response;
    }

    @Step("Assert JSON path '{0}' equals '{1}'")
    public Response assertJsonPathEquals(final String jsonPath, final Object expectedValue) {
        Response response = SerenityRest.lastResponse();
        response.then()
                .assertThat()
                .body(jsonPath, equalTo(expectedValue));
        return response;

    }
        @Step("Assert JSON path '{0}' equals JSON resource '{1}'")
        public Response assertJsonPathEqualsResource(final String jsonPath, final String resourcePath) {
            Response response = SerenityRest.lastResponse();
            Map<String, Object> expectedMap = readJsonResourceAsMap(resourcePath);

            response.then()
                    .assertThat()
                    .body(jsonPath, equalTo(expectedMap));
            return response;
        }

        private Map<String, Object> readJsonResourceAsMap(final String resourcePath) {
            String cleanPath = resourcePath.startsWith("/") ? resourcePath.substring(1) : resourcePath;
            try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(cleanPath)) {
                if (is == null) {
                    throw new IllegalArgumentException("JSON resource not found on classpath: " + cleanPath);
                }
                return OBJECT_MAPPER.readValue(is, new TypeReference<>() {});
            } catch (IOException e) {
                throw new IllegalStateException("Failed to read JSON resource: " + cleanPath, e);
            }
        }


    public static JsonObject getJsonObject(String urlParam) throws IOException {
        URL url = Resources.getResource(urlParam);
        String json = Resources.toString(url, Charsets.UTF_8);
        JsonParser parser = new JsonParser();
        return parser.parse(json).getAsJsonObject();
    }

    public static JsonArray getJsonArray(String urlParam) throws IOException {
        URL url = Resources.getResource(urlParam);
        String json = Resources.toString(url, Charsets.UTF_8);
        JsonParser parser = new JsonParser();
        return parser.parse(json).getAsJsonArray();
    }

    public static String getJsonString(String urlParam) throws IOException {
        URL url = Resources.getResource(urlParam);
        return Resources.toString(url, Charsets.UTF_8);
    }


    }

