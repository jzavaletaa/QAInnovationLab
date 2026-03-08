package com.nttdata.steps;

import com.nttdata.core.DriverManager;
import com.nttdata.page.MercadoLibrePage;
import org.openqa.selenium.WebDriver;



public class MercadoLibreSteps {

    WebDriver driver = DriverManager.getDriver();
    MercadoLibrePage page = new MercadoLibrePage(driver);

    public void abrirMercadoLibre(){
        page.abrirPagina();
    }

    public void buscarProducto(String producto){
        page.buscarProducto(producto);
    }

    public String obtenerPrimerResultado(){
        return page.obtenerPrimerResultado();
    }

}
