import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class DeleteUserTC {
    @Test
    public void validateDeleteUserResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");


        api.delete("api/users/2")
                .addHeader("x-api-key", "reqres-free-v1").perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(204).perform();


        String responseBody = api.getResponseBody();
        SHAFT.Validations.assertThat().object(responseBody).isEqualTo("").perform();
}

}
