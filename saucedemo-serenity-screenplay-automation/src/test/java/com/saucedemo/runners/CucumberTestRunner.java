package com.saucedemo.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner de pruebas: integra Cucumber con Serenity BDD.
 *
 * CucumberWithSerenity: runner JUnit 4 que conecta Cucumber con
 * el motor de reportes y trazabilidad de Serenity BDD.
 *
 * Ejecutar con: gradlew clean test aggregate
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    plugin  = {"pretty"},
    features = "src/test/resources/features",
    glue    = "com.saucedemo.steps",
    tags    = "@smoke"
)
public class CucumberTestRunner {
    // Clase vacía: JUnit + Serenity gestionan la ejecución
}
