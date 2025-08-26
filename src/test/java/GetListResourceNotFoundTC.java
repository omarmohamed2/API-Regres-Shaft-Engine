import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class GetListResourceNotFoundTC {
    @Test
    public void validateResourceNotFoundResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");


        api.get("api/unknown/23")
                .setTargetStatusCode(404)
                .addHeader("x-api-key", "reqres-free-v1")
                .perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(404).perform();


        String responseBody = api.getResponseBody();
        SHAFT.Validations.assertThat().object(responseBody).isEqualTo("{}").perform();
}

}
