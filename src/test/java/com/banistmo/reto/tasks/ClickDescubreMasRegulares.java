package com.banistmo.reto.tasks;

import com.banistmo.reto.ui.PrestamosAutosPage;
import com.banistmo.reto.utils.ScrollUtils;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.JavaScriptClick;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class ClickDescubreMasRegulares implements Task {

    public static ClickDescubreMasRegulares boton() {
        return instrumented(ClickDescubreMasRegulares.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // 1) Asegura inicio arriba (opcional pero ayuda a que el loop sea consistente)
        ScrollUtils.scrollToTop(actor);

        // 2) Baja por pasos hasta que el botón exista en el DOM
        long fin = System.currentTimeMillis() + Duration.ofSeconds(20).toMillis();

        while (System.currentTimeMillis() < fin) {

            boolean existe = !PrestamosAutosPage.BTN_DESCUBRE_MAS_REGULARES.resolveAllFor(actor).isEmpty();
            if (existe) break;

            ScrollUtils.scrollBy(actor, 700);

            try { Thread.sleep(250); } catch (InterruptedException ignored) {}
        }

        // 3) Si después de scrollear no aparece, fallamos con mensaje claro
        if (PrestamosAutosPage.BTN_DESCUBRE_MAS_REGULARES.resolveAllFor(actor).isEmpty()) {
            throw new AssertionError("No apareció el botón 'Descubre más' de Regulares después de hacer scroll. " +
                    "Posible cambio en selector o la sección no cargó.");
        }

        // 4) Centrarlo y click por JS (no depende de estar perfectamente visible)
        var element = PrestamosAutosPage.BTN_DESCUBRE_MAS_REGULARES.resolveFor(actor);
        ScrollUtils.scrollIntoViewCenter(actor, element);
        ScrollUtils.scrollBy(actor, -200); // evita header fijo tapando

        actor.attemptsTo(JavaScriptClick.on(PrestamosAutosPage.BTN_DESCUBRE_MAS_REGULARES));
    }
}
