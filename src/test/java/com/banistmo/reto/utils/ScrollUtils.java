package com.banistmo.reto.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;

public class ScrollUtils {

    private ScrollUtils(){}

    public static void scrollBy(Actor actor, int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
    }

    public static void scrollToTop(Actor actor) {
        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        js.executeScript("window.scrollTo(0, 0);");
    }

    public static void scrollIntoViewCenter(Actor actor, Object webElement) {
        JavascriptExecutor js = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        js.executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", webElement);
    }
}