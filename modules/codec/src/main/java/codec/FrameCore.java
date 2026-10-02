package codec;

public final class FrameCore {
    private FrameCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "player";
        }
        return "player:" + value.trim();
    }
}
