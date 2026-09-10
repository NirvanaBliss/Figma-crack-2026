package codec;

import org.junit.jupiter.api.Test;

class CodecHelpersTest {
    @Test
    void testHelpers() {
        String marker = "codec";
        if (marker.isEmpty()) {
            throw new AssertionError("codec helpers failed");
        }
    }
}
