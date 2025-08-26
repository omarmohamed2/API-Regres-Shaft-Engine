import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class GetListSingleUser {
    @Test
    public void validateSingleUserResponse(){
        SHAFT.API api = new SHAFT.API("https://reqres.in/");
        api.get("api/users?page=2").addHeader("x-api-key", "reqres-free-v1").perform();

        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();


        String id      = api.getResponseJSONValue("data[0].id");
        String email   = api.getResponseJSONValue("data[0].email");
        String first   = api.getResponseJSONValue("data[0].first_name");
        String last    = api.getResponseJSONValue("data[0].last_name");
        String avatar  = api.getResponseJSONValue("data[0].avatar");

        SHAFT.Validations.assertThat().object(id).isNotNull().perform();
        SHAFT.Validations.assertThat().object(email).isNotNull().perform();
        SHAFT.Validations.assertThat().object(first).isNotNull().perform();
        SHAFT.Validations.assertThat().object(last).isNotNull().perform();
        SHAFT.Validations.assertThat().object(avatar).isNotNull().perform();

        SHAFT.Validations.assertThat().object(email)
                .matchesRegex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
                .perform();
    }
}
