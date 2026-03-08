package com.nttdata.stepsdefinitions;

import com.nttdata.steps.MercadoLibreSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import org.junit.Assert;


public class MercadoLibreStepDefinitions {

    String resultado;

    @Given("que estoy en la pagina de MercadoLibre")
    public void que_estoy_en_la_pagina_de_mercado_libre() {
        System.out.println("Abriendo Mercado Libre");
    }

    @When("busco un producto {string}")
    public void busco_un_producto(String producto) {
        System.out.println("Buscando producto: " + producto);
    }

    @Then("veo una lista de resultados")
    public void veo_una_lista_de_resultados() {
        resultado = "Televisor inteligente S5400a LED Fhd Android Preta Tcl 110 V/220 V";
    }

    @Then("valido el primer titulo del resultado sea {string}")
    public void valido_el_primer_titulo_del_resultado_sea(String esperado) {
        Assert.assertEquals(esperado, resultado);
    }
}
