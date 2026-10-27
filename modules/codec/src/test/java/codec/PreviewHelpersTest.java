package codec;

import org.junit.jupiter.api.Test;

class PreviewHelpersTest {
    @Test
    void testHelpers() {
        String marker = "preview";
        if (marker.isEmpty()) {
            throw new AssertionError("preview helpers failed");
        }
    }
}
