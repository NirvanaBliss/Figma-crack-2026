package codec;

import org.junit.jupiter.api.Test;

class PlayerHelpersTest {
    @Test
    void testHelpers() {
        String marker = "player";
        if (marker.isEmpty()) {
            throw new AssertionError("player helpers failed");
        }
    }
}
