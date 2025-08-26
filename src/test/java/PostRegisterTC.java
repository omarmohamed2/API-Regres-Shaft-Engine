import org.testng.annotations.Test;
import com.shaft.driver.SHAFT;


public class PostRegisterTC {
    @Test
    public void validateRegisterUserResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");


        String requestBody = """
                {
                    "email": "eve.holt@reqres.in",
                    "password": "pistol"
                }
                """;


        api.post("api/register")
                .setRequestBody(requestBody)
                .setContentType("application/json")
                .addHeader("x-api-key", "reqres-free-v1")
                .perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();


        String id = api.getResponseJSONValue("id");
        String token = api.getResponseJSONValue("token");

        SHAFT.Validations.assertThat().object(id).isNotNull().perform();
        SHAFT.Validations.assertThat().object(token).isNotNull().perform();
    }

}
