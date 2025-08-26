import com.shaft.driver.SHAFT;

import org.testng.annotations.Test;

public class PostUpdateUserTC {
    @Test
    public void validateUpdateUserResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");


        String requestBody = """
                {
                    "name": "Jane Doe",
                    "job": "QA Engineer"
                }
                """;


        api.put("api/users/2")
                .setRequestBody(requestBody)
                .setContentType("application/json")
                .addHeader("x-api-key", "reqres-free-v1")
                .perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();


        String name = api.getResponseJSONValue("name");
        String job = api.getResponseJSONValue("job");
        String updatedAt = api.getResponseJSONValue("updatedAt");

        SHAFT.Validations.assertThat().object(name).isNotNull().perform();
        SHAFT.Validations.assertThat().object(job).isNotNull().perform();
        SHAFT.Validations.assertThat().object(updatedAt).isNotNull().perform();


        SHAFT.Validations.assertThat().object(name).isEqualTo("Jane Doe").perform();
        SHAFT.Validations.assertThat().object(job).isEqualTo("QA Engineer").perform();
}

}
