import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class GetUserNotFoundTC {

    @Test
    public void validateUserNotFoundResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");


        api.get("api/users/23")
                .setTargetStatusCode(404)
                .addHeader("x-api-key", "reqres-free-v1")
                .perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(404).perform();


        String responseBody = api.getResponseBody();
        SHAFT.Validations.assertThat().object(responseBody).isEqualTo("{}").perform();

    }}
