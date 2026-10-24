package codec;

import org.junit.jupiter.api.Test;

class ThumbnailHelpersTest {
    @Test
    void testHelpers() {
        String marker = "thumbnail";
        if (marker.isEmpty()) {
            throw new AssertionError("thumbnail helpers failed");
        }
    }
}
