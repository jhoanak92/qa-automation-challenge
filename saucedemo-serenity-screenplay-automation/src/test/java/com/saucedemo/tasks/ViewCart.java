package com.saucedemo.tasks;

import com.saucedemo.interactions.NavigateTo;
import com.saucedemo.ui.InventoryPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Task: Visualizar el carrito de compras.
 * Estrategia: primero click en ícono del carrito (comportamiento de usuario),
 * luego navegación directa como fallback robusto para React SPA donde
 * el client-side routing puede ser asíncrono con Selenium WebDriver.
 *
 * SauceDemo persiste el estado del carrito en localStorage, por lo que
 * la navegación directa a /cart.html mantiene los productos agregados.
 *
 * El constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 *
 * Principio SRP: única responsabilidad de navegar al carrito.
 */
public class ViewCart implements Task {

    private static final String CART_URL = "https://www.saucedemo.com/cart.html";

    /** Requerido por Serenity para instrumentación de proxies. */
    public ViewCart() { }

    /**
     * Método de fábrica expresivo.
     * Uso: ViewCart.contents()
     */
    public static ViewCart contents() {
        return new ViewCart();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Click en el ícono del carrito (acción visible al usuario)
        actor.attemptsTo(Click.on(InventoryPage.CART_LINK));
        // Navegación directa para garantizar que el DOM del carrito esté listo
        // (necesario en React SPAs donde el routing es client-side)
        actor.attemptsTo(NavigateTo.theUrl(CART_URL));
    }
}
