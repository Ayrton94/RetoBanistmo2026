package com.banistmo.reto.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PrestamosAutosPage {

    public static final Target TITULO_REGULARES = Target.the("Título Préstamos de Automóviles Regulares")
            .located(By.xpath("//*[contains(normalize-space(),'Préstamos de Automóviles') and contains(normalize-space(),'Regulares')]"));

    public static final Target BTN_DESCUBRE_MAS_REGULARES = Target.the("Botón Descubre más - Regulares")
            .located(By.xpath(
                    "//*[contains(normalize-space(),'Préstamos de Automóviles') and contains(normalize-space(),'Regulares')]" +
                            "/ancestor::*[@data-testid='ml-card'][1]" +
                            "//button[@data-testid='ml-card-actions-button' and contains(@aria-label,'Descubre')]"
            ));

    public static final Target TAB_TASAS_Y_TARIFAS = Target.the("Tab Tasas y tarifas")
            .located(By.xpath("//li[@role='tab' and (contains(@id,'Tasas y tarifas') or contains(.,'Tasas y tarifas'))]"));

    public static final Target LINK_PROHIBICIONES = Target.the("Link Prohibiciones (PDF)")
            .located(By.xpath("//*[self::a or self::button][contains(normalize-space(),'Prohibiciones')]"));
}
