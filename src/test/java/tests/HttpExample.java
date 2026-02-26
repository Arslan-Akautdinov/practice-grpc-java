package tests;

import com.spabl.app.dto.StudentDto;
import org.junit.jupiter.api.Test;

import java.net.URI;

import static io.restassured.RestAssured.given;

public class HttpExample {

    @Test
    public void test() {
        var response = given()
                .get(URI.create("http://localhost:8080/student/1"))
                .then()
                .assertThat()
                .statusCode(200)
                .extract()
                .body()
                .as(StudentDto.class);
        System.out.println(response);
    }
}
