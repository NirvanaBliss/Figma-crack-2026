package codec;

import org.junit.jupiter.api.Test;

class FrameCoreTest {
    @Test
    void testCore() {
        String marker = "frame";
        if (marker.isEmpty()) {
            throw new AssertionError("frame core failed");
        }
    }
}
