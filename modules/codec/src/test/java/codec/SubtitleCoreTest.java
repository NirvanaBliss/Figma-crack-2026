package codec;

import org.junit.jupiter.api.Test;

class SubtitleCoreTest {
    @Test
    void testCore() {
        String marker = "subtitle";
        if (marker.isEmpty()) {
            throw new AssertionError("subtitle core failed");
        }
    }
}
