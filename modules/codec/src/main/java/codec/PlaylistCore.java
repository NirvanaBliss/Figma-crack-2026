package codec;

public final class PlaylistCore {
    private PlaylistCore() {}

    public static String run(String value) {
        if (value == null || value.isEmpty()) {
            return "waveform";
        }
        return "waveform:" + value.trim();
    }
}
