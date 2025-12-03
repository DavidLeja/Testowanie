package org.example;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Slowa {

    public static String pierwszaPolowa(String s) {
        int dlugosc = s.length();
        return s.substring(0, dlugosc / 2);
    }

    public static String drugaPolowa(String s) {
        int indeksPoczatkowy = s.length() / 2;
        return s.substring(indeksPoczatkowy);
    }

    public static char znajdzWspolnyElement(String s) {
        String czesc1 = pierwszaPolowa(s);
        String czesc2 = drugaPolowa(s);

        Set<Character> znakiCzesc1 = new HashSet<>();
        for (char c : czesc1.toCharArray()) {
            znakiCzesc1.add(c);
        }

        for (char c : czesc2.toCharArray()) {
            if (znakiCzesc1.contains(c)) {
                return c;
            }
        }
        return 0;
    }

    public static int obliczPriorytet(char c) {
        if (c >= 'a' && c <= 'z') {
            return c - 'a' + 1;
        } else if (c >= 'A' && c <= 'Z') {
            return c - 'A' + 27;
        } else {
            return 0;
        }
    }

    public static int obliczSumePriorytetow(List<String> wejscie) {
        int lacznaSuma = 0;
        for (String element : wejscie) {
            char wspolnyZnak = znajdzWspolnyElement(element);
            lacznaSuma += obliczPriorytet(wspolnyZnak);
        }
        return lacznaSuma;
    }
}