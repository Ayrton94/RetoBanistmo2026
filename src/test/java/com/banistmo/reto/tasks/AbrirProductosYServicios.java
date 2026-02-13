package com.banistmo.reto.tasks;

import com.banistmo.reto.ui.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AbrirProductosYServicios implements Task {

    public static AbrirProductosYServicios menu() {
        return instrumented(AbrirProductosYServicios.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(HomePage.BTN_PRODUCTOS_Y_SERVICIOS, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(HomePage.BTN_PRODUCTOS_Y_SERVICIOS)
        );
    }
}