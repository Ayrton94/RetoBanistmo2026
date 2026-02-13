package com.banistmo.reto.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {

    public static final Target BTN_PRODUCTOS_Y_SERVICIOS = Target.the("Botón Productos & servicios")
            .located(By.xpath("//button[contains(@class,'submenu-group-button') and contains(.,'Productos')]"));
}
