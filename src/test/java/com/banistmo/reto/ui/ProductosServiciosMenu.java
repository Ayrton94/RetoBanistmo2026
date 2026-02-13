package com.banistmo.reto.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductosServiciosMenu {

    public static final Target LINK_PRESTAMOS_DE_AUTOS = Target.the("Link Préstamos de autos")
            .located(By.cssSelector("a[aria-label='Préstamos de autos'][href='/personas/prestamos/auto']"));
}