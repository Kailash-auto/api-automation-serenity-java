package example.RequestHeadersLibrary;

import io.restassured.specification.RequestSpecification;
import net.serenitybdd.rest.SerenityRest;

public abstract class CustomerHeaders {

    private static final Object X_API_VERSION = "V1";
    static final String xApiVersionKey="x-api-version";
    static final String contentType= "application/json";

    public static RequestSpecification validCustomerSpecification(final String basePath, final String baseURI) {
        return SerenityRest.given().contentType(contentType)
                .baseUri(baseURI).basePath(basePath);
    }

    public static RequestSpecification validCustomerSpecificationWithToken(final String basePath, final String baseURI, final String token) {
        return SerenityRest.given().contentType(contentType)
                .header("x-access-token",token)
                .baseUri(baseURI).basePath(basePath);
    }

 /*   .header("x-customer-type", "DIY")
                .header(xApiVersionKey, X_API_VERSION)*/

    public static RequestSpecification validCustomerSpecificationMissingCustomerType(final String basePath, final String baseURI) {
        return SerenityRest.given().contentType(contentType).header("x-customer-type", "")
                .header(xApiVersionKey, X_API_VERSION).baseUri(baseURI).basePath(basePath);
    }

    public static RequestSpecification validCustomerSpecificationPROCustomerType(final String basePath, final String baseURI) {
        return SerenityRest.given().contentType(contentType).header("x-customer-type", "PRO")
                .header(xApiVersionKey, X_API_VERSION).baseUri(baseURI).basePath(basePath);
    }

}
