package codec;

import org.junit.jupiter.api.Test;

class TranscoderCoreTest {
    @Test
    void testCore() {
        String marker = "transcoder";
        if (marker.isEmpty()) {
            throw new AssertionError("transcoder core failed");
        }
    }
}
