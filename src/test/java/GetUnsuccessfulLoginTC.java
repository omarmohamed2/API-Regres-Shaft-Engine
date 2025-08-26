import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class GetUnsuccessfulLoginTC {
    @Test
    public void validateUnsuccessfulLoginResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");

        String requestBody = """
                {
                    "email": "peter@klaven"
                }
                """;

        api.post("api/login")
                .setRequestBody(requestBody)
                .setContentType("application/json")
                .setTargetStatusCode(400)
                .addHeader("x-api-key", "reqres-free-v1")
                .perform();

        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(400).perform();

        String errorMessage = api.getResponseJSONValue("error");
        SHAFT.Validations.assertThat().object(errorMessage).isEqualTo("Missing password").perform();
}

}
