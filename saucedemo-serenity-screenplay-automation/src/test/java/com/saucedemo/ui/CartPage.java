package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapeo de elementos de la página del carrito de compras.
 * Se usan IDs de elemento como estrategia principal (más robustos que data-test
 * cuando ambos están disponibles).
 */
public class CartPage {

    public static final Target CHECKOUT_BUTTON =
            Target.the("botón de checkout")
                  .locatedBy("#checkout");

    public static final Target CART_ITEMS =
            Target.the("ítems en el carrito")
                  .locatedBy(".cart_item");

    public static final Target CONTINUE_SHOPPING_BUTTON =
            Target.the("botón continuar comprando")
                  .locatedBy("#continue-shopping");
}
