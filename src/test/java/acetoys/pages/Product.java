package acetoys.pages;

import io.gatling.javaapi.core.ChainBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class Product {

    public static ChainBuilder productDetails = exec(
            http("Select 'Flat Screen Tv' Item")
                    .get("/product/flat-screen-tv")
                    .check(status().not(500), status().not(400))
    );

    public static ChainBuilder addToCart = exec(
            http("Add 'Flat Screen Tv' Item to Cart")
                    .get("/cart/add/17")
    );
}
