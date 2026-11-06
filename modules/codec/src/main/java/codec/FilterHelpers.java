package codec;

public final class FilterHelpers {
    private FilterHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "demuxer";
        }
        return "demuxer:" + value.trim();
    }
}
