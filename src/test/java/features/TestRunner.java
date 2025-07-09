package features;

import com.intuit.karate.junit5.Karate;

public class TestRunner {

    @Karate.Test
    public Karate testParallel() {
        return Karate.run("products", "sales").relativeTo(getClass());
    }
}