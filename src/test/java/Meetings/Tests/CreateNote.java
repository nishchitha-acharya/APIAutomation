package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;
import io.restassured.response.Response;

public class CreateNote extends BaseTests {


    // ================= PAYLOAD BUILDER =================
	public Map<String, Object> buildMeetingPayload(String title)
	{
		String discussionPointID = (String) TestContext.get("discussionPointID");
		 Map<String, Object> body = new HashMap<>();
		 body.put("content", title);
		 body.put("discussion_point_id", discussionPointID);
		 body.put("publish_content", true);
		 body.put("private", false);
		 
		 
		return body;
	}

	

    // ================= COMMON API METHOD =================

    public Response createNotes(Map<String, Object> body) {
        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post("https://durjaya.engagedly.com/calendar/v1/meetings/notes")
                .then()
                .extract().response();
    }

    // ================= TEST CASES =================

    @Test(priority = 11)
    public void create_Note_with_MandatoryFields() {

      String title =
             "product update meeting " + System.currentTimeMillis();

        Response response =
        		createNotes(buildMeetingPayload(title));

        response.then()
                .statusCode(201);
       String noteId= response.path("id").toString();
        TestContext.set("noteId", noteId);
       
             
    }

    @Test(priority = 12)
    public void note_mandatoryField_Validation() {
    	 String title = " ";
        Response response =
        		createNotes(buildMeetingPayload(title));

        response.then()
                .statusCode(422);
    }

    @Test(priority = 13)
    public void create_Note_with_SpecialCharacter() {

        String title = "!@#$%^&*(_++L;'.,/]&)_R123";
                

        Response response =
        		createNotes(buildMeetingPayload(title));

        response.then()
                .statusCode(201)
                .body("content", equalTo(title));
               

        System.out.println("Created note: "
                + response.path("id"));
    } 
}
