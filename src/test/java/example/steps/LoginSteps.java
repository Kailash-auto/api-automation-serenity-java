package example.steps;

import com.google.gson.JsonObject;
import example.common.ResponseValidationLibrary;
import example.config.RestClientConfig;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.BeforeAll;

import java.io.IOException;

import static example.RequestHeadersLibrary.CustomerHeaders.validCustomerSpecification;

public class LoginSteps {

    @Steps
    ResponseValidationLibrary responseValidation;

    public static final String API_V1_AUTH_LOGIN="/api/v1/auth/login";
    public static final String API_V1_USERS="/api/v1/users";
    public static final String API_V1_USER_BY_USER_ID="api/v1/users/{userId}";

    public static final String phonenumber="phonenumber";
    public static final String firstname="firstname";

    private static int employeeCardId;
    private static String legacyId;
    private static String lastname;
    private static String phoneNumberKey = "phoneNumber";
    private static String employeeCardIdKey = "employeeCardId";
    private static String emailAddressKey = "emailAddress";

    private static String cadIdJsonKey = "cadId";
    private static String legacyIdJsonKey = "legacyId";
    private static String postCustomerRequestJsonPath = "customer/CUSTOMER_CREATE_VALID_REQUEST.json";
    private static String postCustomerIntgRequestJsonPath =
            "customer/request/POST_REQUEST_INTG_SERVICE.json";
    private static String loginUserRequestJson =
            "request/loginUserRequest.json";
    private static String postCustomerIntgDIYRequestJsonPath =
            "customer/request/POST_REQUEST_INTG_DIY_SERVICE.json";



    public  JsonObject userLoginPayload() throws IOException {
        JsonObject json = responseValidation.getJsonObject(loginUserRequestJson);
      /*  firstname = RandomStringUtils.random(7, generalAlphabets);
        String lastname = RandomStringUtils.random(7, generalAlphabets);
        String emailId = RandomStringUtils.random(8, generalAlphabets) + lowesDotCom;
        phonenumber = RandomStringUtils.random(10, generalNumbers);
        json.addProperty(firstNamejsonKey, firstname);

        json.addProperty(lastNamejsonKey, lastname);
        json.addProperty(emailAddressKey, emailId);
        JsonObject phone = new JsonObject();
        phone.addProperty(phoneNumberKey, phonenumber);
        phone.addProperty("label", "home");
        phone.addProperty("phoneType", "MOB");
        json.add("phone", phone);*/
        return json;
    }


    @Step("login to app")
    public Response loginUser( final String BaseURI) throws IOException {
        final String basepath =API_V1_AUTH_LOGIN;
        return validCustomerSpecification(basepath,BaseURI).body(userLoginPayload().toString()).when().post();

    }








}
