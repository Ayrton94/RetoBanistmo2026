package com.banistmo.reto.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirSitio implements Task {

    private final String url;

    public AbrirSitio(String url) { this.url = url; }

    public static AbrirSitio en(String url) {
        return instrumented(AbrirSitio.class, url);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(url));
    }
}