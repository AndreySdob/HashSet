package ru.netology;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws IOException {
        String source = "CACABABABCCCAABAC";

        System.out.println(hasRepeats(source, 4)); // true
        System.out.println(hasRepeats(source, 5)); // false
    }

    public static boolean hasRepeats(String source, int size) {
        Set<LazyString> slices = new HashSet<>();
        LazyString prev = null;

        for (int i = size; i <= source.length(); i++) {
            LazyString slice;
            if (prev == null) {
                slice = new LazyString(source, i - size, i);
            } else {
                slice = prev.shiftRight();
            }

            if (slices.contains(slice)) {
                return true;
            } else {
                slices.add(slice);
            }
            prev = slice;
        }
        return false;
    }
}
