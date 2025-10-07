package com.nttdata.steps;

import net.serenitybdd.rest.SerenityRest;
import net.thucydides.core.annotations.Step;

import static net.serenitybdd.rest.SerenityRest.restAssuredThat;
import static org.hamcrest.CoreMatchers.equalTo;

public class CrearOrden {

    private static String CREATE_ORDER = "https://petstore.swagger.io/v2/store/order";

    @Step("Crear orden {0} en PetStore")
    public void crearOrden(int id, int petId, int quantity , String shipDate , String status , String complete){
        boolean completeBoolean= false;
        if (complete!=null && complete.equals("true")){
                completeBoolean = true;
        }

        SerenityRest.given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .body("{\n" +
                        "  \"id\":" + id + ",\n" +
                        "  \"petId\":" + petId + ",\n" +
                        "  \"quantity\":" + quantity + ",\n" +
                        "  \"shipDate\": \"" + shipDate + "\",\n" +
                        "  \"status\": \"" + status + "\",\n" +
                        "  \"complete\":" + completeBoolean  + "\n" +
                        "}")
                .log().all()
                .post(CREATE_ORDER)
                .then()
                .log().all()
        ;

    }

    public void validarCodigoRespuesta(int statusCode) {
        restAssuredThat(response -> response.statusCode(statusCode));
    }

    public void validarStatus(String status) {
        restAssuredThat(response -> response.statusCode(200));
        System.out.println("status: " + SerenityRest.lastResponse().body().path("status").toString());
        System.out.println(SerenityRest.lastResponse().print());
    }

    public void validarId(int id) {
        restAssuredThat(response -> response
                        .statusCode(200)
                        .body("id", equalTo(1)));
        System.out.println(SerenityRest.lastResponse().print());
    }

}
