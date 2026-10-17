package codec;

public final class SubtitleCore {
    private SubtitleCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "scanner";
        }
        return "scanner:" + value.trim();
    }
}
