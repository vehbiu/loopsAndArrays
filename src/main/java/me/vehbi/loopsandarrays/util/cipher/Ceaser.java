package me.vehbi.loopsandarrays.util.cipher;

public final class Ceaser {
    private final static String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    public static String encode(String data, int offset) {
        StringBuilder encoded = new StringBuilder();
        for (char c : data.toCharArray()) {
            int index = ALPHABET.indexOf(Character.toLowerCase(c));
            if (index == -1) {
                encoded.append(c);
                continue;
            }
            int newIndex = (index + offset) % ALPHABET.length();
//            encoded.append(
//                    ALPHABET.charAt(newIndex)
//            );
            encoded.append(
                    Character.isUpperCase(c) ?
                            Character.toUpperCase(ALPHABET.charAt(newIndex)) :
                            ALPHABET.charAt(newIndex)
            );
        }
        return encoded.toString();
    }

    public static String decode(String data, int offset) {
        return encode(data, -offset);
    }
}
