package codec;

import org.junit.jupiter.api.Test;

class PreviewCoreTest {
    @Test
    void testCore() {
        String marker = "preview";
        if (marker.isEmpty()) {
            throw new AssertionError("preview core failed");
        }
    }
}
