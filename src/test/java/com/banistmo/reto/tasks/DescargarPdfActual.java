package com.banistmo.reto.tasks;

import com.banistmo.reto.utils.PdfUtils;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import org.openqa.selenium.WebDriver;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Set;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DescargarPdfActual extends PageObject implements Task {

    private final String nombreArchivo;

    public DescargarPdfActual(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public static DescargarPdfActual como(String nombreArchivo) {
        return instrumented(DescargarPdfActual.class, nombreArchivo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = getDriver();

        String ventanaOriginal = driver.getWindowHandle();
        Set<String> ventanasAntes = driver.getWindowHandles();

        // Espera simple a que aparezca una nueva pestaña/ventana
        long fin = System.currentTimeMillis() + Duration.ofSeconds(15).toMillis();
        while (System.currentTimeMillis() < fin) {
            if (driver.getWindowHandles().size() > ventanasAntes.size()) break;
            try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        }

        // Cambiar a la nueva pestaña (si se abrió)
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(ventanaOriginal)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        String url = driver.getCurrentUrl();
        if (!url.toLowerCase().contains(".pdf")) {
            // Algunos visores no muestran .pdf en la url; igual lo intentamos.
            // Pero si de verdad no es PDF, falla para que lo veas rápido.
            throw new AssertionError("No estoy en una URL PDF. URL actual: " + url);
        }

        Path destino = Paths.get("target", "downloads");
        Path pdf = PdfUtils.descargarPdfDesdeUrl(url, destino, nombreArchivo);

        // Guardamos la ruta en Serenity Session para usarla en el THEN
        Serenity.setSessionVariable("RUTA_PDF").to(pdf.toAbsolutePath().toString());

        // (Opcional) regresa a la ventana original
        driver.switchTo().window(ventanaOriginal);
    }
}