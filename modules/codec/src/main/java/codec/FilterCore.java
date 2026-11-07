package codec;

public final class FilterCore {
    private FilterCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "demuxer";
        }
        return "demuxer:" + value.trim();
    }
}
