package demoblaze.api.serenityrest.automation.tasks;

import demoblaze.api.serenityrest.automation.model.AuthCredentials;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.thucydides.core.annotations.Step;

public class Login implements Task {

    private final String username;
    private final String password;

    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static Login withCredentials(String username, String password) {
        return new Login(username, password);
    }

    /**
     * performAs: el Actor realiza la petición POST /login usando CallAnApi.
     *
     * La URL completa se resuelve como: baseUrl + "/login"
     */
    @Step("{0} intenta hacer login con username '#username'")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Post.to("/login")
                .with(request -> request
                    .contentType("application/json")
                    .accept("*/*")
                    .body(new AuthCredentials(username, password))
                )
        );
    }
}
