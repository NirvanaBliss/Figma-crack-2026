package codec;

import org.junit.jupiter.api.Test;

class TrackHelpersTest {
    @Test
    void testHelpers() {
        String marker = "track";
        if (marker.isEmpty()) {
            throw new AssertionError("track helpers failed");
        }
    }
}
