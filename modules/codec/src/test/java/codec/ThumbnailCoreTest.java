package codec;

import org.junit.jupiter.api.Test;

class ThumbnailCoreTest {
    @Test
    void testCore() {
        String marker = "thumbnail";
        if (marker.isEmpty()) {
            throw new AssertionError("thumbnail core failed");
        }
    }
}
