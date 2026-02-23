package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapeo de elementos de la página de inventario/productos.
 * Los botones "Add to cart" se identifican por posición XPath para
 * seleccionar los primeros N productos de forma genérica.
 */
public class InventoryPage {

    public static final Target CART_LINK =
            Target.the("enlace al carrito")
                  .locatedBy(".shopping_cart_link");

    public static final Target CART_BADGE =
            Target.the("contador de productos en carrito")
                  .locatedBy(".shopping_cart_badge");

    public static final Target PRODUCT_LIST =
            Target.the("lista de productos")
                  .locatedBy(".inventory_list");

    /**
     * Retorna el Target del botón "Add to cart" en la posición indicada (1-based).
     * Usa XPath con posición para seleccionar genéricamente cualquier producto.
     */
    public static Target addToCartButtonAt(int position) {
        return Target.the("botón 'Add to cart' #" + position)
                     .locatedBy(
                         String.format("(//button[starts-with(@data-test,'add-to-cart')])[%d]", position)
                     );
    }
}
