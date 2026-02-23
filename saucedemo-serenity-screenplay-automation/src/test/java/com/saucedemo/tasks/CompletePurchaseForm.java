package com.saucedemo.tasks;

import com.saucedemo.interactions.FillField;
import com.saucedemo.interactions.NavigateTo;
import com.saucedemo.ui.CartPage;
import com.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Task: Completar el formulario de información de envío en el checkout (Step 1).
 * Comprende: ir al checkout, navegar directamente a la URL del formulario
 * (React Router fix), llenar datos personales y continuar al resumen.
 *
 * NOTA: SauceDemo usa React Router para navegación client-side.
 * El clic en #checkout dispara el routing pero Selenium puede retornar
 * antes de que el DOM esté listo. Navegamos directamente a la URL como
 * fallback robusto (mismo patrón que ViewCart).
 *
 * El constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 *
 * Principio SRP: única responsabilidad de completar el formulario de compra.
 */
public class CompletePurchaseForm implements Task {

    private String firstName;
    private String lastName;
    private String postalCode;

    /** Requerido por Serenity para instrumentación de proxies. */
    public CompletePurchaseForm() { }

    /** Constructor de inicialización con los datos del formulario. */
    public CompletePurchaseForm(String firstName, String lastName, String postalCode) {
        this.firstName  = firstName;
        this.lastName   = lastName;
        this.postalCode = postalCode;
    }

    /**
     * Método de fábrica expresivo.
     * Uso: CompletePurchaseForm.with("John", "Doe", "12345")
     */
    public static CompletePurchaseForm with(String firstName, String lastName, String postalCode) {
        return new CompletePurchaseForm(firstName, lastName, postalCode);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Clic en checkout + navegación directa (React Router fix, mismo patrón que ViewCart)
        actor.attemptsTo(Click.on(CartPage.CHECKOUT_BUTTON));
        actor.attemptsTo(NavigateTo.theUrl("https://www.saucedemo.com/checkout-step-one.html"));

        // Completar los campos del formulario y continuar
        actor.attemptsTo(
            FillField.withValue(firstName).into(CheckoutPage.FIRST_NAME_FIELD),
            FillField.withValue(lastName).into(CheckoutPage.LAST_NAME_FIELD),
            FillField.withValue(postalCode).into(CheckoutPage.POSTAL_CODE_FIELD),
            Click.on(CheckoutPage.CONTINUE_BUTTON)
        );
    }
}
