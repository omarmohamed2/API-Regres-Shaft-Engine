import org.testng.annotations.Test;
import com.shaft.driver.SHAFT;

public class GetDelayedResponseTC {
    @Test
    public void validateGetUsersWithDelay() {
        SHAFT.API api = new SHAFT.API("https://reqres.in/");

        api.get("api/users?delay=3")
        .addHeader("x-api-key", "reqres-free-v1") .perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();


        long responseTime = api.getResponseTime();
        SHAFT.Validations.assertThat().number(responseTime).isLessThan(4000).perform();
    }
}
