import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;

public class GetListASingleResourceTC {
    @Test
    public void validateSingleResourceResponse() {

        SHAFT.API api = new SHAFT.API("https://reqres.in/");


        api.get("api/unknown/2")
                .addHeader("x-api-key", "reqres-free-v1") .perform();


        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();


        String id = api.getResponseJSONValue("data.id");
        String name = api.getResponseJSONValue("data.name");
        String year = api.getResponseJSONValue("data.year");
        String color = api.getResponseJSONValue("data.color");
        String pantoneValue = api.getResponseJSONValue("data.pantone_value");

        SHAFT.Validations.assertThat().object(id).isNotNull().perform();
        SHAFT.Validations.assertThat().object(name).isNotNull().perform();
        SHAFT.Validations.assertThat().object(year).isNotNull().perform();
        SHAFT.Validations.assertThat().object(color).isNotNull().perform();
        SHAFT.Validations.assertThat().object(pantoneValue).isNotNull().perform();
}

}
