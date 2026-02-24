package Meetings.Tests;
import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;

import TestComponent.BaseTests;

public class DeleteRating extends BaseTests {

    // ================= DATE METHOD =================

	@Test(priority=25)
	public void delete_rating()
   
	{
	         given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/calendar/v1/meetings/ratings/"+ratingId)
	         .then()
	         .statusCode(204).extract().response();
	
			 
    }


    // ================= TEST CASES =================


   
}
