package codec;

public final class TimelineCore {
    private TimelineCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "playlist";
        }
        return "playlist:" + value.trim();
    }
}
