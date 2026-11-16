package codec;

public final class MixerHelpers {
    private MixerHelpers() {}

    public static String normalize(String value) {
        if (value == null) {
            return "publish";
        }
        return "publish:" + value.trim();
    }
}
