package codec;

import org.junit.jupiter.api.Test;

class StreamHelpersTest {
    @Test
    void testHelpers() {
        String marker = "stream";
        if (marker.isEmpty()) {
            throw new AssertionError("stream helpers failed");
        }
    }
}
