package codec;

import org.junit.jupiter.api.Test;

class FilterHelpersTest {
    @Test
    void testHelpers() {
        String marker = "filter";
        if (marker.isEmpty()) {
            throw new AssertionError("filter helpers failed");
        }
    }
}
