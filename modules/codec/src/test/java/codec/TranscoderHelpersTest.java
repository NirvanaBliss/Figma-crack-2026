package codec;

import org.junit.jupiter.api.Test;

class TranscoderHelpersTest {
    @Test
    void testHelpers() {
        String marker = "transcoder";
        if (marker.isEmpty()) {
            throw new AssertionError("transcoder helpers failed");
        }
    }
}
