package codec;

public final class MixerCore {
    private MixerCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "publish";
        }
        return "publish:" + value.trim();
    }
}
