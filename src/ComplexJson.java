import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import files.payload;
import io.restassured.path.json.JsonPath;


public class ComplexJson {
	
	public static void main(String[] args) {
		
		JsonPath NJ= new JsonPath(payload.Course());
		int count = NJ.getInt("courses.size()");
		System.out.println(count);
		int Purchaseamount = NJ.getInt("dashboard.purchaseAmount");
		System.out.println(Purchaseamount);
		String title = NJ.get("courses[2].title");
		System.out.println(title);
		
		for (int i =0;i<count;i++)
		{
		String CourseTitle = NJ.get("courses["+i+"].title");
		System.out.println(CourseTitle);
		}
	}
		
}




		

