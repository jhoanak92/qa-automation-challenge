package com.saucedemo.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

/**
 * Interacción de bajo nivel: limpia un campo y escribe un valor.
 * Patrón fluido: FillField.withValue("text").into(target)
 *
 * NOTA: el constructor público sin argumentos es requerido por el motor
 * de instrumentación de Serenity para crear proxies de reporte.
 *
 * Principio SRP: única responsabilidad de completar un campo de formulario.
 */
public class FillField implements Interaction {

    private String value;
    private Target target;

    /** Constructor requerido por Serenity para instrumentación de proxies. */
    public FillField() { }

    /** Constructor de inicialización completa. */
    public FillField(String value, Target target) {
        this.value  = value;
        this.target = target;
    }

    /** Paso 1: define el valor a ingresar. */
    public static FillField withValue(String value) {
        return new FillField(value, null);
    }

    /** Paso 2: define el campo destino (retorna nueva instancia inmutable). */
    public FillField into(Target target) {
        return new FillField(this.value, target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Clear.field(target),
            Enter.theValue(value).into(target)
        );
    }
}
