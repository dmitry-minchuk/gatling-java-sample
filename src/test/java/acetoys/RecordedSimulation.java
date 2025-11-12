package acetoys;

import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class RecordedSimulation extends Simulation {

  private final HttpProtocolBuilder httpProtocol = http
    .baseUrl("https://acetoys.uk")
    .inferHtmlResources(AllowList(), DenyList(".*\\.js", ".*\\.css", ".*\\.gif", ".*\\.jpeg", ".*\\.jpg", ".*\\.ico", ".*\\.woff", ".*\\.woff2", ".*\\.(t|o)tf", ".*\\.png", ".*\\.svg", ".*detectportal\\.firefox\\.com.*"))
    .acceptHeader("text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7")
    .acceptEncodingHeader("gzip, deflate, br")
    .acceptLanguageHeader("en-GB,en-US;q=0.9,en;q=0.8,ru;q=0.7");

  private ScenarioBuilder scn = scenario("RecordedSimulation")
    .exec(
      http("Open All Products Page")
        .get("/category/all")
              .check(css("meta#_csrf", "content").saveAs("csrfToken"))
              //.check(xpath("//meta[@id='_csrf']/@content").saveAs("csrfToken")) //Not working - <meta> is outside of body
              .check(substring("All Products"))
    )
    .pause(2)
    .exec(
      http("Open 'Grown Ups Toys' Section")
        .get("/category/grown-ups-toys")
    )
    .pause(2)
    .exec(
      http("Select 'Flat Screen Tv' Item")
        .get("/product/flat-screen-tv")
          .check(status().not(500), status().not(400))
    )
    .pause(1)
    .exec(
      http("Add 'Flat Screen Tv' Item to Cart")
        .get("/cart/add/17")
    )
    .pause(1)
    .exec(
      http("View Cart")
        .get("/cart/view")
    )
    .pause(2)
    .exec(
      http("Login")
        .post("/login")
        .formParam("_csrf", "#{csrfToken}")
        .formParam("username", "user2")
        .formParam("password", "pass")
    )
    .pause(3)
    .exec(
      http("Get to Cart Page")
        .get("/cart/add/17?cartPage=true")
        .resources(
          http("Increase-Reduce Amount")
            .get("/cart/subtract/17")
        )
    )
    .pause(2)
    .exec(
      http("Checkout")
        .get("/cart/checkout")
    );

  {
	  setUp(scn.injectOpen(atOnceUsers(1))).protocols(httpProtocol);
  }
}
