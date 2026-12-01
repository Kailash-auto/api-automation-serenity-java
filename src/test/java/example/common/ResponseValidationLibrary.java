package example.common;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.rest.SerenityRest;

import java.util.logging.Logger;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class ResponseValidationLibrary {

    private static final Logger LOGGER = Logger.getLogger(ResponseValidationLibrary.class.getName());

    @Steps(shared = true)
    private ResponseValidationLibrary ResponseValidationLibrary;

    private String customerId;

    private String errorCodeKey = "errors[0].code";
    private String bodyErrorCode = "body.errors[0].code";
    private String bodyErrorMessage = "body.errors[0].message";

    private String errorsMessageKey = "errors[0].message";
    private String datafieldkey = "data";
    private String message = "message";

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

    @Step("Assert Response Schema")
    public Response assertResponseSchema(final String schemaPath) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body(matchesJsonSchemaInClasspath(schemaPath));
        return response;
    }

    @Step("Assert Error Message has : {0},{1},... {n}")
    public Response assertMultipleErrorMessage(final String... errorMessages) {
        Response response = SerenityRest.lastResponse();
        final ValidatableResponse validatableResponse = response.then();
        validatableResponse.assertThat().body("errors.message", hasItems(errorMessages));
        return response;
    }
}
