package com.nttdata.stepsdefinitions;

import com.nttdata.core.DriverManager;
import com.nttdata.steps.StoreSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;


public class StoreStepDefinitions {

    WebDriver driver;
    StoreSteps storeSteps;

    @Given("estoy en la página de la tienda")
    public void abrirPagina(){

        driver = DriverManager.getDriver();
        driver.get("https://qalab.bensg.com/store");

        storeSteps = new StoreSteps(driver);

    }

    @When("doy click en la opción iniciar sesión")
    public void clickLogin(){

        storeSteps.clickLogin();

    }

    @And("doy click en el link text cree una cuenta aquí")
    public void clickCreateAccount(){

        storeSteps.clickCreateAccount();

    }

    @And("lleno los campos del formulario para el registro")
    public void fillForm(){

        String email = "test"+System.currentTimeMillis()+"@mail.com";

        storeSteps.fillRegistration(
                "Juan",
                "Perez",
                email,
                "AndreMateo12*"
        );

    }

    @And("marco la opción recibir ofertas")
    public void selectOffers(){
        storeSteps.selectOptin();
    }
    @And("acepto los términos y condiciones")
    public void acceptTerms(){
        storeSteps.acceptTerms();
    }
    @And("me suscribo al boletín")
    public void subscribeNewsletter(){
        storeSteps.selectNewsletter();
    }
    @And("acepto la privacidad de datos")
    public void acceptPrivacy(){
        storeSteps.acceptPrivacy();
    }

    @And("doy click en el botón guardar")
    public void clickSave(){

        storeSteps.clickSave();

    }

    @Then("debería visualizar mi usuario logeado en la pantalla")
    public void validateLogin(){

        Assert.assertTrue(storeSteps.userLogged());

    }

}