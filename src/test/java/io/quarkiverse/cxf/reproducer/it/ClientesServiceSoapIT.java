package io.quarkiverse.cxf.reproducer.it;

import java.util.concurrent.ExecutionException;

import org.hamcrest.Matchers;
import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusIntegrationTest;
import io.restassured.RestAssured;

@QuarkusIntegrationTest
class ClientesServiceSoapIT  {
    @Test
    void consultarRestringido() throws InterruptedException, ExecutionException {
        RestAssured.given()
        .get("/Rest/buscarCliente")
        .then()
        .statusCode(200)
        .body(Matchers.is("foo"));
    }

}
