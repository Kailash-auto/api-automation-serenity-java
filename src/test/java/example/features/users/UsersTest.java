package example.features.users;

import example.common.ResponseValidationLibrary;
import example.config.ApiConfig;
import example.config.ApiTestSetupExtension;
import example.steps.CustomersSteps;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({SerenityJUnit5Extension.class, ApiTestSetupExtension.class})
@Tag("Users")
class UsersTest {

    private static final String BASE_URL = ApiConfig.baseUrl();

    private static final String USER_BY_ID_RESPONSE_FILE = "/response/responsejsonfile/getUserByUserIdResponseBody.json";
    public String getCustomerByIdResponseSchema3 = "/response/getAllCustomerResponse.json";

    @Steps
    CustomersSteps customersSteps;

    @Steps
    ResponseValidationLibrary responseValidation;

    @Test
    @Tag("smoke")
    @DisplayName("Get all users")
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
        responseValidation.assertJsonPathEqualsResource("data", USER_BY_ID_RESPONSE_FILE);
    }

    @Test
    @Tag("smoke")
    @DisplayName("Get user by invalid userId")
    void getUserByInvalidUserId() {
        customersSteps.getUserById("TestInvalid", BASE_URL);
        responseValidation.assertResponseCode(404);
        responseValidation.assertErrorCode("NOT_FOUND");
    }
}