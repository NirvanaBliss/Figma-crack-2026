package codec;

public final class TimelineHelpers {
    private TimelineHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "playlist";
        }
        return "playlist:" + value.trim();
    }
}
