import org.testng.annotations.Test;

import files.payload;
import io.restassured.path.json.JsonPath;


public class sumofcourse {
	
	@Test
	
	
	public void Sum()
	{
		JsonPath NJ= new JsonPath(payload.Course());
		int count = NJ.getInt("courses.size()");
		System.out.println(count);
	}
	

}
