package codec;

public final class SubtitleHelpers {
    private SubtitleHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "scanner";
        }
        return "scanner:" + value.trim();
    }
}
