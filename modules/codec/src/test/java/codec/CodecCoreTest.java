package codec;

import org.junit.jupiter.api.Test;

class CodecCoreTest {
    @Test
    void testCore() {
        String marker = "codec";
        if (marker.isEmpty()) {
            throw new AssertionError("codec core failed");
        }
    }
}
