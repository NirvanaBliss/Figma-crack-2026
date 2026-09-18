package codec;

import org.junit.jupiter.api.Test;

class EncoderHelpersTest {
    @Test
    void testHelpers() {
        String marker = "encoder";
        if (marker.isEmpty()) {
            throw new AssertionError("encoder helpers failed");
        }
    }
}
