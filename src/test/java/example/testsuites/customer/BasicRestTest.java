package example.testsuites.customer;

import example.common.ResponseValidationLibrary;
import example.steps.CustomersSteps;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.annotations.Title;
import net.serenitybdd.annotations.WithTag;
import net.serenitybdd.annotations.WithTags;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static net.serenitybdd.rest.SerenityRest.given;
import static org.hamcrest.Matchers.*;

@ExtendWith(SerenityJUnit5Extension.class)
@DisplayName("Basic REST Operations")
class BasicRestTest {

    @Steps
    CustomersSteps customersSteps;

    @Steps
    ResponseValidationLibrary responseValidation;

    private static EnvironmentVariables env;
    public static String BASE_URL;

    public  String getCustomerByIdResponseSchema= "/response/getCustomerByIdResponse.json";


    @BeforeAll
    static void configureSerenity() {
        // Set Serenity properties programmatically
        System.setProperty("serenity.project.name", "JSONPlaceholder API Test Suite");
        System.setProperty("serenity.take.screenshots", "DISABLED");
        System.setProperty("restapi.baseurl", "https://api.restful-api.dev/objects");

       // Load variables in Java
        env = SystemEnvironmentVariables.createEnvironmentVariables();
        BASE_URL = env.getProperty("restapi.baseurl");
    }



    @Title("Get user 1")
    @Tag("smoke")
    @DisplayName("get user by userId")
    @Test
    void getUser() {

        customersSteps.getCustomerById("1", BASE_URL);
        responseValidation.assertResponseCode(200);
        responseValidation.assertResponseSchema(getCustomerByIdResponseSchema);
        //responseValidation.assertErrorMessageContains("Leanne Graham");
        //responseValidation.assertErrorMessageContains("Leanne Graham");
    }

    @Test
    @Tag("smoke")
    @DisplayName("Should fetch a single user")
    void shouldFetchSingleUser() {
        given()
                .baseUri(BASE_URL)
                .when()
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Leanne Graham"))
                .body("email", equalTo("Sincere@april.biz"));
    }

    @Test
    @Tag("regression")
    @DisplayName("Should fetch all users")
    void shouldFetchAllUsers() {
        given()
                .baseUri(BASE_URL)
                .when()
                .then()
                .statusCode(200)
                .body("size()", equalTo(10))
                .body("name", hasItems("Leanne Graham", "Ervin Howell"));
    }
}