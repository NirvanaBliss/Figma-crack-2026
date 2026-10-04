package codec;

public final class TrackHelpers {
    private TrackHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "codec";
        }
        return "codec:" + value.trim();
    }
}
