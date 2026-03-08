package com.nttdata.steps;

import com.nttdata.core.DriverManager;
import com.nttdata.page.StorePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class StoreSteps {

    WebDriver driver;
    StorePage page;

    public StoreSteps(WebDriver driver){

        this.driver = driver;
        page = new StorePage();

    }

    public void clickLogin(){

        driver.findElement(page.loginButton).click();

    }

    public void clickCreateAccount(){

        driver.findElement(page.createAccount).click();

    }

    public void fillRegistration(String name,String last,String mail,String pass){

        driver.findElement(page.firstName).sendKeys(name);
        driver.findElement(page.lastName).sendKeys(last);
        driver.findElement(page.email).sendKeys(mail);
        driver.findElement(page.password).sendKeys(pass);

    }
    // NUEVO Metodo para marcar check
    public void selectOptin(){
        WebElement checkbox = driver.findElement(page.optinCheckbox);
        if(!checkbox.isSelected()){
            checkbox.click();
        }
    }
    // check aceptar terminos
    public void acceptTerms(){

        WebElement checkbox = driver.findElement(page.gdprCheckbox);

        if(!checkbox.isSelected()){
            checkbox.click();
        }

    }
    //check suscribir
    public void selectNewsletter(){

        WebElement checkbox = driver.findElement(page.newsletterCheckbox);

        if(!checkbox.isSelected()){
            checkbox.click();
        }

    }
   //check privacidad de datos
    public void acceptPrivacy(){

        WebElement checkbox = driver.findElement(page.privacyCheckbox);

        if(!checkbox.isSelected()){
            checkbox.click();
        }

    }

    public void clickSave(){

        driver.findElement(page.saveButton).click();

    }

    public boolean userLogged(){

        return driver.findElement(page.userAccount).isDisplayed();

    }

}