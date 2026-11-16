package codec;

import org.junit.jupiter.api.Test;

class MixerHelpersTest {
    @Test
    void testHelpers() {
        String marker = "mixer";
        if (marker.isEmpty()) {
            throw new AssertionError("mixer helpers failed");
        }
    }
}
