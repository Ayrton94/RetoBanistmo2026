package com.banistmo.reto.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PrivacyBanner {

    public static final Target BTN_ENTENDIDO = Target.the("Botón Entendido del aviso de privacidad")
            .located(By.xpath("//*[self::button or self::a][contains(.,'Entendido')]"));

    public static final Target BTN_CERRAR_X = Target.the("Botón X para cerrar aviso de privacidad")
            .located(By.xpath("//*[contains(.,'Aviso de Privacidad')]/ancestor::*[self::div or self::section][1]" +
                    "//*[self::button or self::a][contains(@aria-label,'Cerrar') or contains(@class,'close') or normalize-space()='×' or normalize-space()='x']"));
}