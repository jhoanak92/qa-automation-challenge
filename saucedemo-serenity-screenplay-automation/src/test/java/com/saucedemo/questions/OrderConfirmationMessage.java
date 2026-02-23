package com.saucedemo.questions;

import com.saucedemo.interactions.NavigateTo;
import com.saucedemo.ui.ConfirmationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/**
 * Question: Obtiene el mensaje de confirmación de la página de éxito.
 * Navega directamente a checkout-complete.html (React Router fix) y lee
 * el texto del encabezado de confirmación.
 *
 * En el patrón Screenplay, las Questions representan el estado observable
 * del sistema desde la perspectiva del actor.
 *
 * Principio ISP: interfaz Question<String> con único método answeredBy().
 * Principio SRP: única responsabilidad de leer el mensaje de confirmación.
 */
public class OrderConfirmationMessage implements Question<String> {

    /** Requerido por Serenity para instrumentación de proxies. */
    public OrderConfirmationMessage() { }

    /**
     * Método de fábrica expresivo.
     * Uso: OrderConfirmationMessage.displayed()
     */
    public static OrderConfirmationMessage displayed() {
        return new OrderConfirmationMessage();
    }

    /**
     * Resuelve la pregunta: navega a la URL de confirmación (React Router fix)
     * y obtiene el texto del encabezado, convertido a mayúsculas.
     */
    @Override
    public String answeredBy(Actor actor) {
        // Navegación directa para garantizar que el DOM de confirmación esté listo
        actor.attemptsTo(NavigateTo.theUrl("https://www.saucedemo.com/checkout-complete.html"));
        return ConfirmationPage.CONFIRMATION_HEADER
                               .resolveFor(actor)
                               .getText()
                               .toUpperCase()
                               .trim();
    }
}
