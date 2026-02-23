package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapeo de elementos de las páginas de checkout (paso 1 y paso 2).
 * Se usan IDs de elemento como estrategia de localización más robusta.
 */
public class CheckoutPage {

    // ──────────────────────────────────────────
    //  Checkout Step One – Información personal
    // ──────────────────────────────────────────

    public static final Target FIRST_NAME_FIELD =
            Target.the("campo nombre")
                  .locatedBy("#first-name");

    public static final Target LAST_NAME_FIELD =
            Target.the("campo apellido")
                  .locatedBy("#last-name");

    public static final Target POSTAL_CODE_FIELD =
            Target.the("campo código postal")
                  .locatedBy("#postal-code");

    public static final Target CONTINUE_BUTTON =
            Target.the("botón continuar")
                  .locatedBy("#continue");

    // ──────────────────────────────────────────
    //  Checkout Step Two – Resumen y finalización
    // ──────────────────────────────────────────

    public static final Target FINISH_BUTTON =
            Target.the("botón finalizar compra")
                  .locatedBy("#finish");

    public static final Target SUMMARY_TOTAL =
            Target.the("total del pedido")
                  .locatedBy(".summary_total_label");
}
