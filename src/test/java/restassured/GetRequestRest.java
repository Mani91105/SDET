package restassured;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.RequestSpecification;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class GetRequestRest {
    JavascriptExecutor js;

    @Test(enabled = false)
    public void getUser()
    {
        RestAssured.baseURI="https://reqres.in/api/users?page=2";
        given().relaxedHTTPSValidation().header("x-api-key","reqres_3d74667b02be46d3becef9d68e5e7665")
                .when().get("https://reqres.in/api/users?page=2")
                .then().statusCode(200);
    }
    @Test (enabled=false)
    public void queryParam()
    {
        RestAssured.baseURI="https://bookstore.toolsqa.com/BookStore/v1";
        RequestSpecification httpRequest = RestAssured.given();
        Response res = httpRequest.queryParam("ISBN","9781449325862").get("/Book");
        ResponseBody body = res.body();
        String rbdy=body.asString();
        JsonPath jpath = new JsonPath(rbdy);
        String title = jpath.getString("title");
        System.out.println("Book title is: "+title);
        String author = jpath.getString("author");
        System.out.println("Author is: "+author);
    }
    @Test (enabled=true)
    public void iterateHeaders()
    {
        RestAssured.baseURI="https://demoqa.com/BookStore/v1/Books";
        RequestSpecification httpRequest = RestAssured.given().relaxedHTTPSValidation();
        Response response = httpRequest.get("");
        Headers allHeaders = response.headers();
        //All the header information
        for(Header header: allHeaders)
        {
            System.out.println("Key: "+header.getName()+" Value: "+header.getValue());
        }
    }

    @Test (enabled=true)
    public void getBooksDetails()
    {
        RestAssured.baseURI="https://demoqa.com/BookStore/v1/Books";
        RequestSpecification httpRequest = RestAssured.given().relaxedHTTPSValidation();
        Response response = httpRequest.request(Method.GET);
        int code = response.getStatusCode();
        System.out.println("Response code: "+code);
        System.out.println("Response Status: "+ response.getStatusLine());

        //Validation Assert to check the status
        Assert.assertEquals(code, 200);
        System.out.println("Status code is matching");
    }

}
