package API_PractiseSet1;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SimpleMainRestAssured {
	public static void main(String[] args) {
		
		 RestAssured.baseURI = "https://www.google.com";
		// RestAssured restAsured = new RestAssured();//We no need to create object as we do not have 
		 //instance variable (Contrusctor initialize the instance variable and static variable can we declared without object creation)
		 //We also have statis method and static varible so its called utility class Example is Arrays and Math
		 //Request Specification is an interace --> allows to pass or configure variimportant for the request
		 //endpoint, base URL, httpverb, headers, pauload(body)
		 RequestSpecification request = RestAssured.given();
		
		 //Attaching the header informaton to the request which accespts all kind of request
		 RequestSpecification request2 =  request.header("Accept", "*/*");
		 Response response =request2.get();
		 
		 System.out.println(response.asPrettyString()); // asPrettyString is good for redability 
		 System.out.println("STATUS CODE " + response.getStatusCode());
		 System.out.println("Response time" + response.time());
		 
		 
	}

}
