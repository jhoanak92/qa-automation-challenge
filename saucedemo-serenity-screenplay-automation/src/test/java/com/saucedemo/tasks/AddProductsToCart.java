package com.saucedemo.tasks;

import com.saucedemo.ui.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Task: Agregar N productos al carrito desde la página de inventario.
 * Siempre hace clic en la posición [1] del XPath porque tras cada clic
 * el botón cambia a "Remove" y desaparece de la lista de "Add to cart",
 * desplazando el siguiente producto a la posición [1].
 *
 * El constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 *
 * Principio SRP: única responsabilidad de agregar productos al carrito.
 * Principio OCP: el número de productos es configurable sin modificar la clase.
 */
public class AddProductsToCart implements Task {

    private int quantity;

    /** Requerido por Serenity para instrumentación de proxies. */
    public AddProductsToCart() { }

    /** Constructor de inicialización con la cantidad deseada. */
    public AddProductsToCart(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Método de fábrica expresivo.
     * Uso: AddProductsToCart.quantity(2)
     */
    public static AddProductsToCart quantity(int quantity) {
        return new AddProductsToCart(quantity);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Siempre clic en posición [1]: tras cada clic el botón cambia a "Remove"
        // y el siguiente producto ocupa la posición [1] en el XPath.
        for (int i = 0; i < quantity; i++) {
            actor.attemptsTo(
                Click.on(InventoryPage.addToCartButtonAt(1))
            );
        }
    }
}
