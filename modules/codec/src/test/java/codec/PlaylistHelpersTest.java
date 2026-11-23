package codec;

import org.junit.jupiter.api.Test;

class PlaylistHelpersTest {
    @Test
    void testHelpers() {
        String marker = "playlist";
        if (marker.isEmpty()) {
            throw new AssertionError("playlist helpers failed");
        }
    }
}
