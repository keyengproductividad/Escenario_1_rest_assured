package com.nttdata.glue;

import com.nttdata.steps.CrearOrden;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class CrearOrdenStepsDef {

    @Steps
    CrearOrden crearOrden;

    @When("creo la orden con id {int} , petId {int}, quantity {int}, shipDate {string},status {string}, complete {string}")
    public void creoLaOrdenConIdPetIdQuantityShipDateStatusComplete(int id, int petId, int quantity, String shipDate, String status, String complete) {
        // Write code here that turns the phrase above into concrete actions
        crearOrden.crearOrden(id, petId , quantity , shipDate , status , complete );
    }

    @Then("el código de respuesta es {int}")
    public void elCódigoDeRespuestaEs(int statusCode) {
        crearOrden.validarCodigoRespuesta(statusCode);
    }

    @And("el status es {string}")
    public void elStatusEs(String status) {
        crearOrden.validarStatus(status);
    }

    @And("el id es {int}")
    public void elIdEs(int id) {
        // Write code here that turns the phrase above into concrete actions
        crearOrden.validarId(id);
    }
}
