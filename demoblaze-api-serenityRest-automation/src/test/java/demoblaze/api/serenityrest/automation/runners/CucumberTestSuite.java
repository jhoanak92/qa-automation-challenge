package demoblaze.api.serenityrest.automation.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.core.options.Constants.FILTER_TAGS_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * CucumberTestSuite – Runner principal que arranca los escenarios Cucumber bajo JUnit Platform
 *
 * @Suite              → anotación de JUnit Platform Suite (no JUnit 4/5 @Test)
 * @IncludeEngines     → delega la ejecución al motor de Cucumber
 * @SelectClasspathResource → indica la carpeta con los .feature en el classpath
 *
 * Parámetros de configuración de Cucumber:
 *   PLUGIN_PROPERTY_NAME  → SerenityReporterParallel: genera reportes Serenity
 *                           pretty: para escribir los casos en la consola
 *   GLUE_PROPERTY_NAME    → paquete donde están los Step Definitions
 *   FILTER_TAGS_PROPERTY_NAME  → para agregar @tags y ejecutar escenarios especificos
 *
 * NO requiere JUnit @Test directamente; los escenarios los define Cucumber.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(
    key = PLUGIN_PROPERTY_NAME,
    value = "io.cucumber.core.plugin.SerenityReporterParallel,pretty"
)
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "demoblaze.api.serenityrest.automation.stepdefinitions"
)
@ConfigurationParameter(
        key = FILTER_TAGS_PROPERTY_NAME,
        value = ""
)
@ConfigurationParameter(
    key = "cucumber.publish.quiet", //limpiar consola
    value = "true"
)
public class CucumberTestSuite {
}
