import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

public class CountriesTest {



    @Test
    public void schemaValidationTest(){
        String baseUrl = "https://restcountries.com/v3.1/";
        String path = "all/?fields=name";

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .log().all()
                .get(baseUrl+path)
                .then()
                .log().all().extract().response();

        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File("src/test/java/schemas/countries.json")));
    }

    @Test
    public void confirmationOfCountries(){
        String baseUrl = "https://restcountries.com/v3.1/";
        String path = "all/?fields=name";

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .log().all()
                .get(baseUrl+path)
                .then()
                .log().all().extract().response();

        ArrayList<String> countries = response.jsonPath().get();
        Assert.assertEquals(countries.size(),195);
    }

    @Test
    public void validateLanguages(){
        String baseUrl = "https://restcountries.com/v3.1/";
        String path = "name/South Africa";

        Response response = RestAssured.given()
                .contentType(ContentType.JSON)
                .log().all()
                .get(baseUrl+path)
                .then()
                .log().all().extract().response();

        ArrayList<Object> languages = response.jsonPath().get("languages");
        HashMap language = (HashMap) languages.get(0);
        if (language.containsKey("SASL")){
            Assert.assertTrue(true);
        } else {
            Assert.fail("South African Sign Language (SASL) does not exist");
        }
    }
}
