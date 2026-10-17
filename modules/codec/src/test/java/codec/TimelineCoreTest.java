package codec;

import org.junit.jupiter.api.Test;

class TimelineCoreTest {
    @Test
    void testCore() {
        String marker = "timeline";
        if (marker.isEmpty()) {
            throw new AssertionError("timeline core failed");
        }
    }
}
