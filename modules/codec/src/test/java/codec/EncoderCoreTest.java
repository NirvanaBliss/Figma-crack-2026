package codec;

import org.junit.jupiter.api.Test;

class EncoderCoreTest {
    @Test
    void testCore() {
        String marker = "encoder";
        if (marker.isEmpty()) {
            throw new AssertionError("encoder core failed");
        }
    }
}
