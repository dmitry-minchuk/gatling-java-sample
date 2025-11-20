package acetoys.simulation;

import acetoys.pages.Cart;
import acetoys.pages.Category;
import acetoys.pages.Login;
import acetoys.pages.Product;
import io.gatling.javaapi.core.ScenarioBuilder;

import static io.gatling.javaapi.core.CoreDsl.scenario;

public class TestScenario {

    public static ScenarioBuilder simpleTest = scenario("Simple Test Scenario")
            .exec(Category.allProductsPage)
            .pause(2)
            .exec(Category.grownUpToys)
            .pause(2)
            .exec(Product.productDetails)
            .pause(2)
            .exec(Product.addToCart)
            .pause(1)
            .exec(Cart.viewCart)
            .pause(2)
            .exec(Login.login)
            .pause(3)
            .exec(Cart.increaseProductAmount)
            .pause(2)
            .exec(Cart.checkout);
}
