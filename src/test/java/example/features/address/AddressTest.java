package example.features.address;

import example.common.ResponseValidationLibrary;
import example.config.ApiConfig;
import example.steps.CustomersSteps;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.annotations.Title;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;


@ExtendWith(SerenityJUnit5Extension.class)
@DisplayName("Address")
class AddressTest {

    @Steps
    CustomersSteps customersSteps;

    @Steps
    ResponseValidationLibrary responseValidation;

    private static final EnvironmentVariables ENV = SystemEnvironmentVariables.createEnvironmentVariables();
    private static String BASE_URL= ApiConfig.baseUrl();

    public String getCustomerByIdResponseSchema3 = "/response/getAllCustomerResponse.json";
    public String getCustomerByIdResponseFile = "/response/responsejsonfile/getUserByUserIdResponseBody.json";




    @Title("all userss")
    @Tag("smoke")
    @DisplayName("get all users")
    @Test
    void getAllUser() {
        customersSteps.getAllCustomer(BASE_URL);
        responseValidation.assertResponseCode(200);
        responseValidation.assertResponseSchema2(getCustomerByIdResponseSchema3);
    }

    @Test
    @Tag("smoke")
    @DisplayName("Should fetch a single user")
    void getUserByUserId() {
        customersSteps.getUserById("1", BASE_URL);
        responseValidation.assertResponseCode(200);
        responseValidation.assertDataFieldEquals("firstName", "Priya");
        responseValidation.assertJsonPathEqualsResource("data", getCustomerByIdResponseFile);

    }

    @Test
    @Tag("smoke")
    @DisplayName("get user by invalid userId")
    void getUserByInvalidUserId() {
        customersSteps.getUserById("TestInvalid", BASE_URL);
        responseValidation.assertResponseCode(404);
        responseValidation.assertErrorCode("NOT_FOUND");
    }
}