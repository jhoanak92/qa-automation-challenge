package demoblaze.api.serenityrest.automation.questions;

import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.rest.questions.LastResponse;


public class ResponseBody {

    /**
     * Retorna una Question<String> con el body completo de la última respuesta como texto.
     */
    public static Question<String> asText() {
        return actor -> {
            Response response = LastResponse.received().answeredBy(actor);
            return response.getBody().asString();
        };
    }

    /**
     * Retorna una Question<Boolean> que indica si el body contiene "Auth_token:".
     */
    public static Question<Boolean> containsAuthToken() {
        return actor -> {
            String body = LastResponse.received().answeredBy(actor).getBody().asString();
            return body.contains("Auth_token:");
        };
    }
}
