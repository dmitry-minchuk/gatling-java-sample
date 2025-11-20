package acetoys.pages;

import io.gatling.javaapi.core.ChainBuilder;
import io.gatling.javaapi.core.FeederBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;

public class Category {

    public static FeederBuilder<String> categoryFeeder = csv("data/productCategories.csv");

    public static ChainBuilder allProductsPage = exec(
            http("Open All Products Page")
                    .get("/category/all")
                    .check(css("meta#_csrf", "content").saveAs("csrfToken"))
                    //.check(xpath("//meta[@id='_csrf']/@content").saveAs("csrfToken")) //Not working - <meta> is outside of body
                    .check(substring("All Products"))
    );

    public static ChainBuilder grownUpToys = exec(
            http("Open 'Grown Ups Toys' Section")
                    .get("/category/grown-ups-toys")
    );

    public static ChainBuilder productListByCategory = feed(categoryFeeder).exec(
            http("Open '#{categoryName}' Section")
                    .get("/category/#{categorySlug}")
                    .check(css("#categoryName").isEL("#{categoryName}"))
    );
}
