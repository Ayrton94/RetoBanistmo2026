package com.banistmo.reto.stepdefinitions;

import com.banistmo.reto.tasks.*;
import com.banistmo.reto.utils.PdfUtils;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.WebDriver;

import java.nio.file.Path;
import java.nio.file.Paths;

public class BanistmoSteps {

    private Actor actor = Actor.named("Automatizador");

    @Managed(driver = "chrome")
    WebDriver driver;

    @Before
    public void setUp() {
        actor.can(BrowseTheWeb.with(driver));
        driver.manage().window().maximize();
    }

    @Given("que ingreso a Banistmo Personas")
    public void queIngresoABanistmoPersonas() {
        actor.attemptsTo(AbrirSitio.en("https://www.banistmo.com/personas"), CerrarAvisoPrivacidad.siAparece());
    }

    @When("navego a Prestamos de Autos desde Productos y Servicios")
    public void navegoAPrestamosDeAutos() {
        actor.attemptsTo(
                AbrirProductosYServicios.menu(),
                IrAPrestamosDeAutos.opcion()
        );
    }

    @When("ingreso a Prestamos de Automoviles Regulares con {string}")
    public void ingresoAPrestamosRegularesConDescubreMas(String boton) {
        actor.attemptsTo(ClickDescubreMasRegulares.boton());
    }

    @When("abro Tasas y tarifas y selecciono Prohibiciones")
    public void abroTasasYTarifasYSeleccionoProhibiciones() {
        actor.attemptsTo(
                IrATasasYTarifas.tab(),
                AbrirProhibicionesPdf.link(),
                DescargarPdfActual.como("prohibiciones.pdf")
        );
    }

    @Then("el PDF descargado debe ser el correcto")
    public void elPdfDebeSerCorrecto() {
        String ruta = Serenity.sessionVariableCalled("RUTA_PDF");
        Path pdf = Paths.get(ruta);

        // 1) archivo no vacío
        PdfUtils.validarTamanoMinimo(pdf, 20_000);

        // 2) contenido esperado
        PdfUtils.validarQueContiene(pdf,
                "Prohibiciones"
        );
    }
}