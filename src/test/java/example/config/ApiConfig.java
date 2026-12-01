package example.config;

import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

public final class ApiConfig {

    private static final EnvironmentVariables ENV = SystemEnvironmentVariables.createEnvironmentVariables();
    private static final String BASE_URL_KEY = "restapi.baseurl";

    private ApiConfig() {
    }

    public static String baseUrl() {
        String value = ENV.getProperty(BASE_URL_KEY);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Property '" + BASE_URL_KEY + "' is not set in serenity.properties or system properties"
            );
        }
        return value;
    }
}