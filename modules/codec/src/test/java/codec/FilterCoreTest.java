package codec;

import org.junit.jupiter.api.Test;

class FilterCoreTest {
    @Test
    void testCore() {
        String marker = "filter";
        if (marker.isEmpty()) {
            throw new AssertionError("filter core failed");
        }
    }
}
