package com.nttdata.steps;

import com.nttdata.model.Orden;
import io.restassured.response.Response;
import static net.serenitybdd.rest.SerenityRest.given;
import static net.serenitybdd.rest.SerenityRest.lastResponse;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class OrdenStep {

    private static String URL_BASE = "https://petstore.swagger.io/v2";
    private Orden orden;
    Response response;

    public void definirurl(String url){
        URL_BASE = url;
    };

    public void consultaOrden(int orderId){
         response =  given()
                .baseUri(URL_BASE)
                .log()
                .all()
                .when()
                .get("/store/order/"+orderId);
        if(response.statusCode() == 200){
            orden = response.as(Orden.class);
            imprimirOrden();
            System.out.println(orden.getId());
        } else if (response.statusCode() == 404){
            String message = response.toString();
            System.out.println(message);
        }

    }

    public void imprimirOrden() {
        //Convertimos el objeto JSON a un List
        int id = response.jsonPath().getInt("id");
        int petId = response.jsonPath().getInt("petId");
        int quantity = response.jsonPath().getInt("quantity");
        String shipDate = response.jsonPath().getString("shipDate");
        String status = response.jsonPath().getString("status");
       // boolean complete = response.jsonPath().getBoolean("complete");
        Orden orden = new Orden();
        orden.setId(id);
        orden.setPetId(petId);
        orden.setQuantity(quantity);
        orden.setShipDate(shipDate);
        orden.setStatus(status);
        //orden.setComplete(complete);
        System.out.println("OrderId: "+orden.getId());
        System.out.println("petId: "+orden.getPetId());
        System.out.println("quantity: "+orden.getQuantity());
        System.out.println("shipDate: "+orden.getShipDate());
        System.out.println("status: "+orden.getStatus());
        System.out.println("OrderId: "+orden.getId());
    }

    public void validarCOdigoRespuesta(int statusCode){
        assertThat(lastResponse().statusCode(),is(statusCode));
    }
}
