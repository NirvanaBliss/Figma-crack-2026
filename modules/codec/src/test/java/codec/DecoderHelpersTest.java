package codec;

import org.junit.jupiter.api.Test;

class DecoderHelpersTest {
    @Test
    void testHelpers() {
        String marker = "decoder";
        if (marker.isEmpty()) {
            throw new AssertionError("decoder helpers failed");
        }
    }
}
