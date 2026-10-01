package codec;

public final class FrameHelpers {
    private FrameHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "player";
        }
        return "player:" + value.trim();
    }
}
