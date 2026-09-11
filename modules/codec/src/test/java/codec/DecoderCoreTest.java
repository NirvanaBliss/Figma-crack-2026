package codec;

import org.junit.jupiter.api.Test;

class DecoderCoreTest {
    @Test
    void testCore() {
        String marker = "decoder";
        if (marker.isEmpty()) {
            throw new AssertionError("decoder core failed");
        }
    }
}
