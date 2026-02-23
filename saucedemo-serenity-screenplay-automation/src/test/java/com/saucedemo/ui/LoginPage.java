package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Mapeo de elementos de la página de Login.
 * Estrategia de localización: IDs de elemento (más estables y robustos).
 * Los data-test attributes son equivalentes pero los IDs tienen mejor soporte
 * cross-browser con Selenium WebDriver.
 */
public class LoginPage {

    public static final String URL = "https://www.saucedemo.com/";

    public static final Target USERNAME_FIELD =
            Target.the("campo de usuario")
                  .locatedBy("#user-name");

    public static final Target PASSWORD_FIELD =
            Target.the("campo de contraseña")
                  .locatedBy("#password");

    public static final Target LOGIN_BUTTON =
            Target.the("botón de login")
                  .locatedBy("#login-button");

    public static final Target ERROR_MESSAGE =
            Target.the("mensaje de error")
                  .locatedBy("[data-test='error']");
}
