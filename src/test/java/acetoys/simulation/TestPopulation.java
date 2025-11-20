package acetoys.simulation;

import io.gatling.javaapi.core.PopulationBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;

public class TestPopulation {

    public static PopulationBuilder simpleSimulation = TestScenario.simpleTest.injectOpen(
            atOnceUsers(1),
            rampUsers(3).during(3),
            nothingFor(3),
            constantUsersPerSec(5).during(3),
            rampUsersPerSec(5).to(7).during(2),
            constantUsersPerSec(7).during(3),
            rampUsersPerSec(7).to(0).during(5));
}

