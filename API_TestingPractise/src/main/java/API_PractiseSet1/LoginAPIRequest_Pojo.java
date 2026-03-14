package API_PractiseSet1;



import static io.restassured.RestAssured.*;

import Pojo_Classes.UserLoginCredentials;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class LoginAPIRequest_Pojo {
	public static void main(String[] args) {
	     UserLoginCredentials userCreds = new UserLoginCredentials("iamsup", "password");
		given().baseUri("http://64.227.160.186:9000/v1")
		.and().contentType(ContentType.JSON)
		.and().accept(ContentType.JSON).and().body(userCreds).log().headers().when()
		.post("login")
		.then().log().body().statusCode(200).and().extract().response();
	
	}

}
