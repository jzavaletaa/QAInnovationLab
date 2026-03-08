package com.nttdata.page;

import com.nttdata.core.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MercadoLibrePage {

    WebDriver driver;

    By buscador = By.name("as_word");
    By primerResultado = By.cssSelector(".ui-search-result__title");

    public MercadoLibrePage(WebDriver driver){
        this.driver = driver;
    }

    public void abrirPagina(){
        driver.get("https://www.mercadolibre.com.pe");
    }

    public void buscarProducto(String producto){
        driver.findElement(buscador).sendKeys(producto);
        driver.findElement(buscador).submit();
    }

    public String obtenerPrimerResultado(){
        return driver.findElement(primerResultado).getText();
    }
}
