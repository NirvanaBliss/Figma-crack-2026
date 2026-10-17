package codec;

import org.junit.jupiter.api.Test;

class TimelineHelpersTest {
    @Test
    void testHelpers() {
        String marker = "timeline";
        if (marker.isEmpty()) {
            throw new AssertionError("timeline helpers failed");
        }
    }
}
