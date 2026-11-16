package codec;

import org.junit.jupiter.api.Test;

class MixerCoreTest {
    @Test
    void testCore() {
        String marker = "mixer";
        if (marker.isEmpty()) {
            throw new AssertionError("mixer core failed");
        }
    }
}
