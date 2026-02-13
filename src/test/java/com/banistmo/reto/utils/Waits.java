package com.banistmo.reto.utils;

import net.serenitybdd.core.pages.WebElementFacade;

public class Waits {

    private Waits() {}

    public static void esperarVisible(WebElementFacade element) {
        element.waitUntilVisible();
        element.waitUntilEnabled();
    }
}