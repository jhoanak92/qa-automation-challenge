package demoblaze.api.serenityrest.automation.tasks;

import demoblaze.api.serenityrest.automation.model.AuthCredentials;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.thucydides.core.annotations.Step;

public class SignUp implements Task {

    private final String username;
    private final String password;

    public SignUp(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public static SignUp withCredentials(String username, String password) {
        return new SignUp(username, password);
    }

    /**
     * @Step anota el paso en el reporte Serenity con el nombre del actor.
     */
    @Step("{0} intenta registrarse con username '#username'")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Post.to("/signup")
                .with(request -> request
                    .contentType("application/json")
                    .accept("*/*")
                    .body(new AuthCredentials(username, password))
                )
        );
    }
}
