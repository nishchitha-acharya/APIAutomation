package IDP.Tests;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.ExtentListeners;
import io.restassured.response.Response;

public class DeleteMilestone extends BaseTests {
	
		@Test(priority = 12) // Creating IDP with all the mandatory fields
		public void tc_delete_milestone() {

			Response response=  given()
	         .spec(requestSpec)
	         .when()
	         .delete("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId+"/milestones/"+milestoneID)
	         .then()
	         .statusCode(204).extract().response();
			 ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
		       ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
			

	    
		} 

}
