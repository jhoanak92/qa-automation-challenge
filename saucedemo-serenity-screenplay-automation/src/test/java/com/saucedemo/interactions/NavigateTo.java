package com.saucedemo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Open;

/**
 * Interacción de bajo nivel: navega a una URL específica.
 * Patrón fluido: NavigateTo.theUrl("https://...")
 *
 * El constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 *
 * Principio SRP: única responsabilidad de navegar a una URL.
 */
public class NavigateTo implements Interaction {

    private String url;

    /** Constructor requerido por Serenity para instrumentación de proxies. */
    public NavigateTo() { }

    /** Constructor de inicialización. */
    public NavigateTo(String url) {
        this.url = url;
    }

    /** Método de fábrica expresivo. */
    public static NavigateTo theUrl(String url) {
        return new NavigateTo(url);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(url));
    }
}
