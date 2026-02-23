package com.saucedemo.tasks;

import com.saucedemo.interactions.FillField;
import com.saucedemo.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Task: Iniciar sesión con las credenciales proporcionadas.
 *
 * El constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 * Serenity copia los valores de los campos via reflexión al proxy.
 *
 * Principio SRP: única responsabilidad de autenticar al usuario.
 */
public class Login implements Task {

    private String username;
    private String password;

    /** Requerido por Serenity para instrumentación de proxies. */
    public Login() { }

    /** Constructor de inicialización con credenciales. */
    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Método de fábrica expresivo.
     * Uso: Login.withCredentials("standard_user", "secret_sauce")
     */
    public static Login withCredentials(String username, String password) {
        return new Login(username, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            FillField.withValue(username).into(LoginPage.USERNAME_FIELD),
            FillField.withValue(password).into(LoginPage.PASSWORD_FIELD),
            Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
