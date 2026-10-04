package codec;

public final class TrackCore {
    private TrackCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "codec";
        }
        return "codec:" + value.trim();
    }
}
