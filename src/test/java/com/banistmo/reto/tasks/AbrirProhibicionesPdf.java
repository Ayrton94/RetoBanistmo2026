package com.banistmo.reto.tasks;

import com.banistmo.reto.ui.PrestamosAutosPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AbrirProhibicionesPdf implements Task {

    public static AbrirProhibicionesPdf link() {
        return instrumented(AbrirProhibicionesPdf.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(PrestamosAutosPage.LINK_PROHIBICIONES),
                WaitUntil.the(PrestamosAutosPage.LINK_PROHIBICIONES, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(PrestamosAutosPage.LINK_PROHIBICIONES)
        );
    }
}