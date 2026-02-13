package com.banistmo.reto.tasks;

import com.banistmo.reto.ui.PrivacyBanner;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CerrarAvisoPrivacidad implements Task {

    public static CerrarAvisoPrivacidad siAparece() {
        return instrumented(CerrarAvisoPrivacidad.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        // Intento 1: click en "Entendido" si existe y está visible
        if (PrivacyBanner.BTN_ENTENDIDO.resolveFor(actor).isCurrentlyVisible()) {
            actor.attemptsTo(Click.on(PrivacyBanner.BTN_ENTENDIDO));
            return;
        }

        // Intento 2: click en la X si existe y está visible
        if (PrivacyBanner.BTN_CERRAR_X.resolveFor(actor).isCurrentlyVisible()) {
            actor.attemptsTo(Click.on(PrivacyBanner.BTN_CERRAR_X));
        }
    }
}