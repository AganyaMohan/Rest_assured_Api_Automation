import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.payload;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;

public class Addlibrary {
	
	@Test(dataProvider="Booksdata")
	
	public void book(String isbn,String aisle)
	
	{
		RestAssured.baseURI = "http://216.10.245.166";
		String addbooks = given().header("Content-Type","application/json").body(payload.addbook("teste","243562"))
		.when().post("Library/Addbook.php").
		then().log().all().statusCode(200).extract().response().asString();
		System.out.println(addbooks);
	    JsonPath js4 = new JsonPath(addbooks);
		String id = js4.get("ID");
		System.out.println("The ID is "+id);
		
	}
	
@DataProvider(name = "Booksdata")

public Object[][] getdata()
{

	return new Object[][] {{"teste2","4252525"},{"teste3","46474647"},{"teste4","4536553"} };
}

}
