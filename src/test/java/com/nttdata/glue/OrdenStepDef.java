package com.nttdata.glue;

import com.nttdata.steps.OrdenStep;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class OrdenStepDef {

    @Steps
    OrdenStep orden;


    @Given("estoy en la pagina de orden")
    public void estoyEnLaPaginaDeMascota() {

    }

    @When("hago la consulta de la orden con el id {int}")
    public void hagoLaConsultaDeLaORdenConElId(int idORden) {
        orden.consultaOrden(idORden);

    }

    @Then("el código de la respuesta de orden es {int}")
    public void elCódigoDeLaRespuestaDeMascotaEs(int statusCode) {
        orden.validarCOdigoRespuesta(statusCode);
    }

}
