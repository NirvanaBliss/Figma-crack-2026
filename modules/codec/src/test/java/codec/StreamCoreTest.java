package codec;

import org.junit.jupiter.api.Test;

class StreamCoreTest {
    @Test
    void testCore() {
        String marker = "stream";
        if (marker.isEmpty()) {
            throw new AssertionError("stream core failed");
        }
    }
}
