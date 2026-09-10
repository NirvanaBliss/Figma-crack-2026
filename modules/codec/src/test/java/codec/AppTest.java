package codec;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void test_codec() {
        String marker = "codec";
        if (marker.isEmpty()) {
            throw new AssertionError("codec failed");
        }
    }

    // TEST_EXTEND
}
