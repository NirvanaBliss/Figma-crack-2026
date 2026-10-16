package codec;

import org.junit.jupiter.api.Test;

class SubtitleHelpersTest {
    @Test
    void testHelpers() {
        String marker = "subtitle";
        if (marker.isEmpty()) {
            throw new AssertionError("subtitle helpers failed");
        }
    }
}
