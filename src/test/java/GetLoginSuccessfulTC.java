import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class GetLoginSuccessfulTC {
    @Test
            public void validateUsersResponse() {
        SHAFT.API api = new SHAFT.API("https://reqres.in/");
        api.get("api/login").addHeader("x-api-key", "reqres-free-v1").perform();

        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();
    }
}
