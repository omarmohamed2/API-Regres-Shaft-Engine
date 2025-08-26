import com.shaft.driver.SHAFT;
import org.testng.annotations.Test;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.restassured.response.Response;

public class GetListAllResourcesTC {
    @Test
    public void listAllResources(){
        SHAFT.API api = new SHAFT.API("https://reqres.in/");
        api.get("api/unknwon").addHeader("x-api-key", "reqres-free-v1").perform();

        int statusCode = api.getResponseStatusCode();
        SHAFT.Validations.assertThat().number(statusCode).isEqualTo(200).perform();

        SHAFT.Validations.assertThat()
                .number(Integer.parseInt(api.getResponseJSONValue("page").toString()))
                .isEqualTo(1)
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

        SHAFT.Validations.assertThat()
                .number(Integer.parseInt(api.getResponseJSONValue("data[0].id").toString()))
                .isEqualTo(1)
                .perform();

        Response response = api.getResponse();
        String jsonResponse = response.asString();

        JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();
        JsonArray dataArray = jsonObject.getAsJsonArray("data");


        boolean foundCerulean = false;
        boolean foundFuchsiaRose = false;

        for (int i = 0; i < dataArray.size(); i++) {
            JsonObject item = dataArray.get(i).getAsJsonObject();
            String name = item.get("name").getAsString();

            if(name.equalsIgnoreCase("cerulean")) {
                foundCerulean = true;
            }
            if(name.equalsIgnoreCase("fuchsia rose")) {
                foundFuchsiaRose = true;
            }


            if(foundCerulean && foundFuchsiaRose) {
                break;
            }
        }

        SHAFT.Validations.assertThat().object(foundCerulean).isTrue().perform();
        SHAFT.Validations.assertThat().object(foundFuchsiaRose).isTrue().perform();
    }

}
