import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.payload;


public class Basic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Given - All Input Details
		//When - Submit the API
		//Then - Validate the Response

		
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		String response = given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(payload.Addplace()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope",equalTo("APP")).extract().response().asString();
		System.out.println(response);
		JsonPath js = new JsonPath(response);
		String Placeid = js.get("place_id");
		System.out.println(Placeid);
		String newaddress = "70 winter walk, Africa";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "\"place_id\":\""+Placeid+"\",\r\n"
				+ "\"address\":\""+newaddress+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "").when().put("/maps/api/place/update/json").then().assertThat().log().all().statusCode(200);
		
		String getresponse = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", Placeid)
		.when().get("/maps/api/place/get/json").then().assertThat().log().all().statusCode(200).extract().response().asString();
		JsonPath js2 = new JsonPath(getresponse);
		String add = js2.get("address");
		System.out.println(add);
	}
		
	}




		