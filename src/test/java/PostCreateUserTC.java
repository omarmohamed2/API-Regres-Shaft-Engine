import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class PostCreateUserTC {
    @Test
    public void validateCreateUserResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");


        String requestBody = """
                {
                    "name": "John Doe",
                    "job": "Software Engineer"
                }
                """;


        api.post("api/users")
                .setRequestBody(requestBody)
                .setContentType("application/json")
                .addHeader("x-api-key", "reqres-free-v1")
                .perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(201).perform();


        String name = api.getResponseJSONValue("name");
        String job = api.getResponseJSONValue("job");
        String id = api.getResponseJSONValue("id");
        String createdAt = api.getResponseJSONValue("createdAt");

        SHAFT.Validations.assertThat().object(name).isNotNull().perform();
        SHAFT.Validations.assertThat().object(job).isNotNull().perform();
        SHAFT.Validations.assertThat().object(id).isNotNull().perform();
        SHAFT.Validations.assertThat().object(createdAt).isNotNull().perform();


        SHAFT.Validations.assertThat().object(name).isEqualTo("John Doe").perform();
        SHAFT.Validations.assertThat().object(job).isEqualTo("Software Engineer").perform();}

}
