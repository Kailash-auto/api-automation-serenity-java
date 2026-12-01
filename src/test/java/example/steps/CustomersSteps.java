package example.steps;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;

import static example.RequestHeadersLibrary.CustomerHeaders.validCustomerSpecification;

public class CustomersSteps {

    public static final String customer_url_customerId="/{customerId}";
    public static final String custId="{customerId}";


    @Step("Get customer by identity Id: {0}")
    public Response getCustomerById(final String customerId, final String BaseURI){
        final String basepath =customer_url_customerId.replace(custId,customerId);
        return validCustomerSpecification(basepath,BaseURI).when().get();

    }


}
