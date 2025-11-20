package acetoys.pages;

import io.gatling.javaapi.core.ChainBuilder;
import io.gatling.javaapi.core.FeederBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;

public class Login {

    private static final FeederBuilder<String> users = csv("data/users.csv").circular();

    public static ChainBuilder login = feed(users).exec(
            http("Login with user '#{login}'")
                    .post("/login")
                    .formParam("_csrf", "#{csrfToken}")
                    .formParam("username", "#{login}")
                    .formParam("password", "#{password}")
    );

}
