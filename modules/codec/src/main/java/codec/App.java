package codec;

public class App {
    public static String feature_codec(String value) {
        if (value == null || value.isEmpty()) {
            return "filter";
        }
        return "filter:" + value.trim();
    }

    // EXTEND

    public static void main(String[] args) {
        System.out.println("codec");
    }
}
