package com.datastructure.Pattern.String;

import java.util.ArrayList;
import java.util.List;

public class EncodeAndDecodeStrings {
    // Encodes a list of strings to a single string.
    public String encode(String[] strs) {
        StringBuilder encoded = new StringBuilder();
        for (String str : strs) {
            encoded.append(str.length()).append('#').append(str);
        }
        return encoded.toString();
    }
    // Decodes a single string to a list of strings.
    public String[] decode(String s) {
        List<String> decoded = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (s.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(s.substring(i, j));
            decoded.add(s.substring(j + 1, j + 1 + length));
            i = j + 1 + length;
        }
        return decoded.toArray(new String[0]);
    }

    public static void main(String[] args) {
        EncodeAndDecodeStrings codec = new EncodeAndDecodeStrings();
        String[] original = {"hello", "world", "this", "is", "a", "test"};
        String encoded = codec.encode(original);
        System.out.println("Encoded: " + encoded);
        String[] decoded = codec.decode(encoded);
        System.out.print("Decoded: ");
        for (String str : decoded) {
            System.out.print(str + " ");
        }

    }
}
