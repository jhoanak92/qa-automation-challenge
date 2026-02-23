package com.saucedemo.tasks;

import com.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Task: Finalizar la compra desde el resumen del pedido (Checkout Step 2).
 * CompletePurchaseForm ya navegó a checkout-step-two.html al hacer clic en
 * "Continue"; esta tarea simplemente espera que el botón "Finish" esté
 * disponible (implicit wait de 15 s configurado en serenity.conf) y lo pulsa.
 *
 * NOTA: No se navega directamente a la URL porque eso provoca una recarga
 * completa de la página (Open.url ≡ driver.get), lo que reinicia el estado
 * Redux de SauceDemo y elimina el contexto del checkout iniciado en step-one,
 * mostrando el resumen vacío con $0 en lugar de los productos añadidos al carrito.
 *
 * El constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 *
 * Principio SRP: única responsabilidad de confirmar y finalizar el pedido.
 */
public class FinishPurchase implements Task {

    /** Requerido por Serenity para instrumentación de proxies. */
    public FinishPurchase() { }

    /**
     * Método de fábrica expresivo.
     * Uso: FinishPurchase.order()
     */
    public static FinishPurchase order() {
        return new FinishPurchase();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // CompletePurchaseForm ya navegó a checkout-step-two vía React Router.
        // El implicit wait (15 s) garantiza que el DOM esté listo antes del clic.
        
        actor.attemptsTo(Click.on(CheckoutPage.FINISH_BUTTON));
    }
}
