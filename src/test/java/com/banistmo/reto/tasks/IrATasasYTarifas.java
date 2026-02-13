package com.banistmo.reto.tasks;

import com.banistmo.reto.ui.PrestamosAutosPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class IrATasasYTarifas implements Task {

    public static IrATasasYTarifas tab() {
        return instrumented(IrATasasYTarifas.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Scroll.to(PrestamosAutosPage.TAB_TASAS_Y_TARIFAS),
                WaitUntil.the(PrestamosAutosPage.TAB_TASAS_Y_TARIFAS, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(PrestamosAutosPage.TAB_TASAS_Y_TARIFAS)
        );
    }
}