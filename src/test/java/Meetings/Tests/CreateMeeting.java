package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import io.restassured.response.Response;

public class CreateMeeting extends BaseTests {

    // ================= DATE METHOD =================

    public String currentFormattedDate() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH);
        return LocalDate.now().format(formatter);
    }

    // ================= PAYLOAD BUILDER =================

    public Map<String, Object> buildMeetingPayload(String title,
                                                   String timezone) {

        String startDate = currentFormattedDate();

        Map<String, Object> body = new HashMap<>();

        body.put("event_name", title);
        body.put("attendees", Arrays.asList(
                "adminperformance@teamyogi.com",
                "deeson@teamyogi.com"
        ));
        body.put("start_time", startDate + " 14:30");
        body.put("end_time", startDate + " 15:00");
        body.put("timezone", timezone);
        body.put("conference_type", "none");
        body.put("description", "");
        body.put("scope", "system");
        body.put("meeting_type", "meeting");
        body.put("bot_enabled", false);

        return body;
    }

    // ================= COMMON API METHOD =================

    public Response createMeeting(Map<String, Object> body) {
        return  given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post("https://durjaya.engagedly.com/calendar/v1/meetings/")
                .then()
                .extract().response();
    }

    // ================= TEST CASES =================

    @Test(priority = 1)
    public void create_Meeting_with_MandatoryFields() {

        String meetingTitle =
                "product update meeting " + System.currentTimeMillis();

        Response response =
                createMeeting(buildMeetingPayload(meetingTitle,
                        "Asia/Kolkata"));

         response.then()
                .statusCode(201)
                .body("data.title", equalTo(meetingTitle));
         meetingId = response.path("data.id").toString();   

        System.out.println("Created Meeting: "
                + response.path("data.id"));
    }

    @Test(priority = 2)
    public void create_meeting_mandatoryField_Validation() {

        Response response =
                createMeeting(buildMeetingPayload(" ",
                        "Asia/Kolkata"));

        response.then()
                .statusCode(201);
        String id= response.path("data.id").toString();
        given()
        .spec(requestSpec)
        .when()
        .delete("https://durjaya.engagedly.com/calendar/v1/meetings/"+id)
        .then()
        .statusCode(204);
        
    }

   @Test(priority = 3)
    public void create_Meeting_with_Different_Timezone() {

        String meetingTitle =
                "product update meeting " + System.currentTimeMillis();

        Response response =
                createMeeting(buildMeetingPayload(meetingTitle,
                        "America/Adak"));

         response.then()
                .statusCode(201)
                .body("data.title", equalTo(meetingTitle))
                .body("data.timezone", equalTo("America/Adak"));

     String id= response.path("data.id").toString();
     given()
     .spec(requestSpec)
     .when()
     .delete("https://durjaya.engagedly.com/calendar/v1/meetings/"+id)
     .then()
     .statusCode(204);
     
     
        
        
        
    } 
}
