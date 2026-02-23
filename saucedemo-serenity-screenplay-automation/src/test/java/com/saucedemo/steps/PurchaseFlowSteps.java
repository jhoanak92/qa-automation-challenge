package com.saucedemo.steps;

import com.saucedemo.questions.OrderConfirmationMessage;
import com.saucedemo.tasks.*;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

/**
 * Step Definitions: vincula los pasos de Gherkin con las Tasks del patrón Screenplay.
 *
 * Sigue el principio SRP: cada método tiene una única responsabilidad
 * que delega completamente a una Task especializada.
 */
public class PurchaseFlowSteps {

    // ──────────────────────────────────────────
    //  Configuración del escenario
    // ──────────────────────────────────────────

    @Before
    public void setStage() {
        // OnlineCast configura automáticamente el navegador según serenity.conf
        OnStage.setTheStage(new OnlineCast());
    }

    // ──────────────────────────────────────────
    //  Background
    // ──────────────────────────────────────────

    @Given("the user is on the SauceDemo login page")
    public void theUserIsOnTheSauceDemoLoginPage() {
        OnStage.theActorCalled("Comprador").attemptsTo(
            NavigateToLoginPage.page()
        );
    }

    // ──────────────────────────────────────────
    //  Steps del escenario principal
    // ──────────────────────────────────────────

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWith(String username, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            Login.withCredentials(username, password)
        );
    }

    @And("the user adds {int} products to the cart")
    public void theUserAddsProductsToTheCart(int quantity) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            AddProductsToCart.quantity(quantity)
        );
    }

    @And("the user views the cart")
    public void theUserViewsTheCart() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            ViewCart.contents()
        );
    }

    @And("the user completes the purchase form with first name {string}, last name {string} and postal code {string}")
    public void theUserCompletesThePurchaseForm(String firstName, String lastName, String postalCode) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            CompletePurchaseForm.with(firstName, lastName, postalCode)
        );
    }

    @And("the user finalizes the order")
    public void theUserFinalizesTheOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            FinishPurchase.order()
        );
    }

    @Then("the confirmation message {string} should be displayed")
    public void theConfirmationMessageShouldBeDisplayed(String expectedMessage) {
        OnStage.theActorInTheSpotlight().should(
            seeThat(
                "el mensaje de confirmación",
                OrderConfirmationMessage.displayed(),
                containsString(expectedMessage)
            )
        );
    }
}
