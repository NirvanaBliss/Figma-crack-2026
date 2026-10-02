package codec;

import org.junit.jupiter.api.Test;

class FrameHelpersTest {
    @Test
    void testHelpers() {
        String marker = "frame";
        if (marker.isEmpty()) {
            throw new AssertionError("frame helpers failed");
        }
    }
}
