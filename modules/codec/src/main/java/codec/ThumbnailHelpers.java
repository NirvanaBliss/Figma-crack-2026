package codec;

public final class ThumbnailHelpers {
    private ThumbnailHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "decoder";
        }
        return "decoder:" + value.trim();
    }
}
