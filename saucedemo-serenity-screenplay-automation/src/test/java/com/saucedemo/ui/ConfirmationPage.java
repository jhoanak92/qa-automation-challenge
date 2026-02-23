package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapeo de elementos de la página de confirmación de pedido.
 */
public class ConfirmationPage {

    public static final Target CONFIRMATION_HEADER =
            Target.the("encabezado de confirmación de orden")
                  .locatedBy(".complete-header");

    public static final Target CONFIRMATION_TEXT =
            Target.the("texto de confirmación")
                  .locatedBy(".complete-text");

    public static final Target BACK_HOME_BUTTON =
            Target.the("botón volver al inicio")
                  .locatedBy("[data-test='back-to-products']");
}
