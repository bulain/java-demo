package org.apache.commons.lang;

import java.util.ArrayList;
import java.util.List;

public class StringUtils {

    private StringUtils() {
    }

    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    public static boolean isBlank(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNotBlank(String str) {
        return !isBlank(str);
    }

    public static String trim(String str) {
        return str == null ? null : str.trim();
    }

    public static String leftPad(String str, int size, char padChar) {
        if (str == null) {
            return null;
        }
        if (size <= 0) {
            return str;
        }
        int padSize = size - str.length();
        if (padSize <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(size);
        for (int i = 0; i < padSize; i++) {
            sb.append(padChar);
        }
        sb.append(str);
        return sb.toString();
    }

    public static String[] split(String str, char separatorChar) {
        if (str == null) {
            return null;
        }
        List<String> list = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == separatorChar) {
                if (i > start) {
                    list.add(str.substring(start, i));
                }
                start = i + 1;
            }
        }
        if (start < str.length()) {
            list.add(str.substring(start));
        }
        return list.isEmpty() ? ArrayUtils.EMPTY_STRING_ARRAY : list.toArray(new String[0]);
    }

    public static String[] split(String str, String separatorChars) {
        if (str == null) {
            return null;
        }
        if (separatorChars == null || separatorChars.length() == 0) {
            return new String[] { str };
        }
        List<String> list = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < str.length(); i++) {
            if (separatorChars.indexOf(str.charAt(i)) >= 0) {
                if (i > start) {
                    list.add(str.substring(start, i));
                }
                start = i + 1;
            }
        }
        if (start < str.length()) {
            list.add(str.substring(start));
        }
        return list.isEmpty() ? ArrayUtils.EMPTY_STRING_ARRAY : list.toArray(new String[0]);
    }
}
