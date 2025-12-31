package com.lauluna.labolinker.utilities;

public class Strings {

    /**
     * Takes a decimal number on a String, and returns the number with only the amount of characters to keep
     * before the comma.
     *
     * @param str the input String
     * @param number the amount of characters to keep before the comma
     * @return the processed output string
     *
     * Example:
     * Strings.truncateBeforeComma("0,9868", 2);
     * 0,98
     */
    public static String truncateBeforeComma(String str, int number){
        String[] s = str.split(",");
        StringBuilder sb = new StringBuilder();
        sb.append(s[0]).append(",").append(s[1], 0, number);
        return sb.toString();
    }
}
