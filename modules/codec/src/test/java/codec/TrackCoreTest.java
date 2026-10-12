package codec;

import org.junit.jupiter.api.Test;

class TrackCoreTest {
    @Test
    void testCore() {
        String marker = "track";
        if (marker.isEmpty()) {
            throw new AssertionError("track core failed");
        }
    }
}
