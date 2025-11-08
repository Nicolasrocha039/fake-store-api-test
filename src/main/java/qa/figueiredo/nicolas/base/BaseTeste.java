package qa.figueiredo.nicolas.base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeTest;

import static io.restassured.RestAssured.*;

public abstract class BaseTeste {
    protected BaseTeste(){}
    protected static RequestSpecification spec;

    @BeforeTest
    public static void preCondicao(){
        spec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri("https://qualidade-treinamento-rest-api-v0.dev.sicredi.cloud/")
                .setBasePath("/api/v1")
                .addFilter(new ResponseLoggingFilter())
                .addFilter(new RequestLoggingFilter())
                .build();

        enableLoggingOfRequestAndResponseIfValidationFails();
    }

}
