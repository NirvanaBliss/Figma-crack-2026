package codec;

public final class ThumbnailCore {
    private ThumbnailCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "decoder";
        }
        return "decoder:" + value.trim();
    }
}
