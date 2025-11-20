package acetoys.pages;

import io.gatling.javaapi.core.ChainBuilder;
import io.gatling.javaapi.core.FeederBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;

public class Cart {

    public static ChainBuilder viewCart = exec(
            http("View Cart")
                    .get("/cart/view")
    );

    public static ChainBuilder increaseProductAmount = exec(
            http("Get to Cart Page")
                    .get("/cart/add/17?cartPage=true")
    );

    public static ChainBuilder decreaseProductAmount = exec(
            http("Increase-Reduce Amount")
                    .get("/cart/subtract/17")
    );

    public static ChainBuilder checkout = exec(
            http("Checkout")
                    .get("/cart/checkout")
    );

}
