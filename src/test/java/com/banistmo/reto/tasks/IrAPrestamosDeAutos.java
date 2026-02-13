package com.banistmo.reto.tasks;

import com.banistmo.reto.ui.ProductosServiciosMenu;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class IrAPrestamosDeAutos implements Task {

    public static IrAPrestamosDeAutos opcion() {
        return instrumented(IrAPrestamosDeAutos.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ProductosServiciosMenu.LINK_PRESTAMOS_DE_AUTOS, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(ProductosServiciosMenu.LINK_PRESTAMOS_DE_AUTOS)
        );
    }
}