package example.features.login;

import example.common.ResponseValidationLibrary;
import example.config.ApiConfig;
import example.steps.CustomersSteps;
import example.steps.LoginSteps;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.annotations.Title;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.rest.SerenityRest;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.io.IOException;

@ExtendWith(SerenityJUnit5Extension.class)
@Tag("Login")
public class LoginTest {
    @Steps
    LoginSteps loginSteps;

    @Steps CustomersSteps customersSteps;

    @Steps
    ResponseValidationLibrary responseValidation;

    private static final EnvironmentVariables ENV = SystemEnvironmentVariables.createEnvironmentVariables();
    private static String BASE_URL= ApiConfig.baseUrl();;


  /*  @BeforeAll
    static void setUpBaseUrl() {
        BASE_URL = ENV.getProperty("restapi.baseurl");
        if (BASE_URL == null || BASE_URL.isBlank()) {
            throw new IllegalStateException("Property 'restapi.baseurl' is not set in serenity.properties or system properties");
        }

            RestClientConfig.configure();


    }*/


    @Title("user login")
    @Tag("smoke")
    @DisplayName("login user")
    @Test
    void loginUser() throws IOException {
        loginSteps.loginUser(BASE_URL);
        responseValidation.assertResponseCode(200);
        String Accestoken =SerenityRest.lastResponse().body().jsonPath().get("data.accessToken");

        System.out.println(Accestoken);

        customersSteps.getAllCustomerWithToken(BASE_URL,Accestoken);
    }

}
