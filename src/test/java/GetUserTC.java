import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class GetUserTC {
    @Test
    public void validateUsersResponse() {
        SHAFT.API api = new SHAFT.API("https://reqres.in/");
        api.get("api/users?page=2").addHeader("x-api-key", "reqres-free-v1").perform();

        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();



        SHAFT.Validations.assertThat()
                .number(Integer.parseInt(api.getResponseJSONValue("page").toString()))
                .isEqualTo(2)
                .perform();

        SHAFT.Validations.assertThat()
                .number(Integer.parseInt(api.getResponseJSONValue("per_page").toString()))
                .isEqualTo(6)
                .perform();

        SHAFT.Validations.assertThat()
                .number(Integer.parseInt(api.getResponseJSONValue("total").toString()))
                .isEqualTo(12)
                .perform();

        SHAFT.Validations.assertThat()
                .number(Integer.parseInt(api.getResponseJSONValue("total_pages").toString()))
                .isEqualTo(2)
                .perform();

        String responseBody = api.getResponseBody();
        SHAFT.Validations.assertThat()
                .object(responseBody)
                .contains("George")
                .perform();
    }

}
