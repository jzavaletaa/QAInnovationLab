package com.nttdata.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class StorePage {
    //BOTON DE LOGIN
    public By loginButton = By.cssSelector("a[href*='iniciar-sesion']");
//LINK DE CREAR CUENTA
public By createAccount = By.cssSelector("a[data-link-action='display-register-form']");

    // Campos de registro
    public By firstName = By.name("firstname");

    public By lastName = By.name("lastname");

    public By email = By.name("email");

    public By password = By.name("password");

    // checkbox recibir ofertas
    public By optinCheckbox = By.name("optin");

    //checkbox aceptar politicas
    public By gdprCheckbox = By.name("psgdpr");

    //checkbox suscribir
    public By newsletterCheckbox = By.name("newsletter");

    //check privacidad de datos
    public By privacyCheckbox = By.name("customer_privacy");

    // Botón de guardar
    public By saveButton = By.cssSelector("button[data-link-action='save-customer']");

    // Usuario logueado
    public By userAccount = By.cssSelector(".account");

}