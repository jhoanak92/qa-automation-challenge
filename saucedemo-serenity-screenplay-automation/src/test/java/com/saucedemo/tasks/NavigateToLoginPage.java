package com.saucedemo.tasks;

import com.saucedemo.interactions.NavigateTo;
import com.saucedemo.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

/**
 * Task: Navegar a la página de login de SauceDemo.
 *
 * El constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 *
 * Principio SRP: única responsabilidad de abrir la página inicial.
 */
public class NavigateToLoginPage implements Task {

    /** Requerido por Serenity para instrumentación de proxies. */
    public NavigateToLoginPage() { }

    /** Método de fábrica estático – expresa la intención del negocio. */
    public static NavigateToLoginPage page() {
        return new NavigateToLoginPage();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            NavigateTo.theUrl(LoginPage.URL)
        );
    }
}
