package Meetings.Tests;
import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;

public class DeleteRating extends BaseTests {

	
    
	
	@Test(priority = 25)
	public void delete_rating() {

	    String ratingId = (String) TestContext.get("ratingId");
	    System.out.println("Rating ID from context: " + ratingId);

	    given()
	        .spec(requestSpec)
	        .when()
	        .delete("https://durjaya.engagedly.com/calendar/v1/meetings/ratings/" + ratingId)
	        .then()
	        .statusCode(204);
	}



   
}
