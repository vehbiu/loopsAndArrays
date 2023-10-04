package me.vehbi.loopsandarrays.util.cipher;

import java.util.HashMap;

public final class AtBash {
//    private final static HashMap<Character, Character> CHARACTER_MAP = new HashMap<>() {{
//        put('a', 'z'); put('b', 'y'); put('c', 'x'); put('d', 'w'); put('e', 'v'); put('f', 'u');
//        put('g', 's'); put('h', 'r'); put('i', 'q'); put('j', 'p'); put('k', 'o'); put('l', 'n');
//        put('m', 'n'); put('n', 'm'); put('o', 'l'); put('p', 'k'); put('q', 'j'); put('r', 'i');
//        put('s', 'h'); put('t', 'g'); put('u', 'f'); put('v', 'e'); put('w', 'd'); put('x', 'c');
//        put('y', 'b'); put('z', 'a');
//    }};
//
//    public static String encode(String data) {
//        StringBuilder encoded = new StringBuilder();
//        for (char c: data.toCharArray()) {
//            if (CHARACTER_MAP.get(Character.toLowerCase(c)) == null) {
//                encoded.append(c);
//                continue;
//            }
//            encoded.append(
//                    Character.isUpperCase(c) ? Character.toUpperCase(
//                            CHARACTER_MAP.get(Character.toLowerCase(c))
//                    ) : CHARACTER_MAP.get(c)
//            );
//
//        }
//        return encoded.toString();
//    };

    /**
     * Encode some data with AtBash
     * @param data The data to encode
     * @return String with encoded data
     */
    public static String encode(String data) {
        StringBuilder encoded = new StringBuilder();
        for (char c: data.toCharArray()) {
            if (!Character.isLetter(c)) {
               encoded.append(c);
               continue;
            }
            // ('Z' - c) - Get offset, + 'A' because it's ASCII table, add the offset.
            char replaced = (char)(('z' - Character.toLowerCase(c)) + 'a');
            if (Character.isUpperCase(c)) {
                replaced = Character.toUpperCase(replaced);
            }
            encoded.append(replaced);
//            encoded.append((char)replaced);
        }
        return encoded.toString();
    }
    /**
     * Decode some data with AtBash
     * @param data The data to decode
     * @return String with decoded data
     */
    public static String decode(String data) {
        return encode(data);
    };

}
