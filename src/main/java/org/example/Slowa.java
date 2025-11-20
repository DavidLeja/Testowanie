package org.example;

public class Slowa {


    public static String pierwszaPolowa(String s) {
        int len = s.length()/2;
        String output = "";
        for (int i = 0; i < len; i++) {
            output += s.charAt(i);
        }
        return output;
    }


    public static String drugaPolowa(String s) {
        return "";
    }
}
