package example.steps;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;

import static example.RequestHeadersLibrary.CustomerHeaders.validCustomerSpecification;
import static example.RequestHeadersLibrary.CustomerHeaders.validCustomerSpecificationWithToken;

public class CustomersSteps {

    public static final String customer_url_customerId="/{customerId}";
    public static final String API_V1_USERS="/api/v1/users";
    public static final String API_V1_USER_BY_USER_ID="api/v1/users/{userId}";

    public static final String custId="{customerId}";
    public static final String USER_ID="{userId}";



    @Step("Get customer by identity Id: {0}")
    public Response getUserById(final String userId, final String BaseURI){
        final String basepath =API_V1_USER_BY_USER_ID.replace(USER_ID,userId);
        return validCustomerSpecification(basepath,BaseURI).when().get();

    }

    @Step("Get all customers")
    public Response getAllCustomer( final String BaseURI){
        final String basepath =API_V1_USERS;
        return validCustomerSpecification(basepath,BaseURI).when().get();

    }

    @Step("Get all customers")
    public Response getAllCustomerWithToken( final String BaseURI, String token){
        final String basepath =API_V1_USERS;
        return validCustomerSpecificationWithToken(basepath,BaseURI,token).when().get();

    }



}
