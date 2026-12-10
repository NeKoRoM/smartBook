package com.applovin.exoplayer2.common.base;

/* JADX INFO: loaded from: classes11.dex */
public final class Ascii {
    public static final byte ACK = 6;
    public static final byte BEL = 7;

    /* JADX INFO: renamed from: BS */
    public static final byte f52479BS = 8;
    public static final byte CAN = 24;
    private static final char CASE_MASK = ' ';

    /* JADX INFO: renamed from: CR */
    public static final byte f52480CR = 13;
    public static final byte DC1 = 17;
    public static final byte DC2 = 18;
    public static final byte DC3 = 19;
    public static final byte DC4 = 20;
    public static final byte DEL = 127;
    public static final byte DLE = 16;

    /* JADX INFO: renamed from: EM */
    public static final byte f52481EM = 25;
    public static final byte ENQ = 5;
    public static final byte EOT = 4;
    public static final byte ESC = 27;
    public static final byte ETB = 23;
    public static final byte ETX = 3;

    /* JADX INFO: renamed from: FF */
    public static final byte f52482FF = 12;

    /* JADX INFO: renamed from: FS */
    public static final byte f52483FS = 28;

    /* JADX INFO: renamed from: GS */
    public static final byte f52484GS = 29;

    /* JADX INFO: renamed from: HT */
    public static final byte f52485HT = 9;

    /* JADX INFO: renamed from: LF */
    public static final byte f52486LF = 10;
    public static final char MAX = 127;
    public static final char MIN = 0;
    public static final byte NAK = 21;

    /* JADX INFO: renamed from: NL */
    public static final byte f52487NL = 10;
    public static final byte NUL = 0;

    /* JADX INFO: renamed from: RS */
    public static final byte f52488RS = 30;

    /* JADX INFO: renamed from: SI */
    public static final byte f52489SI = 15;

    /* JADX INFO: renamed from: SO */
    public static final byte f52490SO = 14;
    public static final byte SOH = 1;

    /* JADX INFO: renamed from: SP */
    public static final byte f52491SP = 32;
    public static final byte SPACE = 32;
    public static final byte STX = 2;
    public static final byte SUB = 26;
    public static final byte SYN = 22;

    /* JADX INFO: renamed from: US */
    public static final byte f52492US = 31;

    /* JADX INFO: renamed from: VT */
    public static final byte f52493VT = 11;
    public static final byte XOFF = 19;
    public static final byte XON = 17;

    private Ascii() {
    }

    public static boolean equalsIgnoreCase(CharSequence charSequence, CharSequence charSequence2) {
        int alphaIndex;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = charSequence.charAt(i3);
            char cCharAt2 = charSequence2.charAt(i3);
            if (cCharAt != cCharAt2 && ((alphaIndex = getAlphaIndex(cCharAt)) >= 26 || alphaIndex != getAlphaIndex(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    private static int getAlphaIndex(char c3) {
        return (char) ((c3 | CASE_MASK) - 97);
    }

    public static boolean isLowerCase(char c3) {
        return c3 >= 'a' && c3 <= 'z';
    }

    public static boolean isUpperCase(char c3) {
        return c3 >= 'A' && c3 <= 'Z';
    }

    public static char toLowerCase(char c3) {
        return isUpperCase(c3) ? (char) (c3 ^ CASE_MASK) : c3;
    }

    public static String toLowerCase(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return toLowerCase((String) charSequence);
        }
        int length = charSequence.length();
        char[] cArr = new char[length];
        for (int i3 = 0; i3 < length; i3++) {
            cArr[i3] = toLowerCase(charSequence.charAt(i3));
        }
        return String.valueOf(cArr);
    }

    public static String toLowerCase(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            if (isUpperCase(str.charAt(i3))) {
                char[] charArray = str.toCharArray();
                while (i3 < length) {
                    char c3 = charArray[i3];
                    if (isUpperCase(c3)) {
                        charArray[i3] = (char) (c3 ^ CASE_MASK);
                    }
                    i3++;
                }
                return String.valueOf(charArray);
            }
            i3++;
        }
        return str;
    }

    public static char toUpperCase(char c3) {
        return isLowerCase(c3) ? (char) (c3 ^ CASE_MASK) : c3;
    }

    public static String toUpperCase(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return toUpperCase((String) charSequence);
        }
        int length = charSequence.length();
        char[] cArr = new char[length];
        for (int i3 = 0; i3 < length; i3++) {
            cArr[i3] = toUpperCase(charSequence.charAt(i3));
        }
        return String.valueOf(cArr);
    }

    public static String toUpperCase(String str) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            if (isLowerCase(str.charAt(i3))) {
                char[] charArray = str.toCharArray();
                while (i3 < length) {
                    char c3 = charArray[i3];
                    if (isLowerCase(c3)) {
                        charArray[i3] = (char) (c3 ^ CASE_MASK);
                    }
                    i3++;
                }
                return String.valueOf(charArray);
            }
            i3++;
        }
        return str;
    }

    public static String truncate(CharSequence charSequence, int i3, String str) {
        Preconditions.checkNotNull(charSequence);
        int length = i3 - str.length();
        Preconditions.checkArgument(length >= 0, "maxLength (%s) must be >= length of the truncation indicator (%s)", i3, str.length());
        int length2 = charSequence.length();
        CharSequence charSequence2 = charSequence;
        if (length2 <= i3) {
            String string = charSequence.toString();
            int length3 = string.length();
            charSequence2 = string;
            if (length3 <= i3) {
                return string;
            }
        }
        StringBuilder sb = new StringBuilder(i3);
        sb.append(charSequence2, 0, length);
        sb.append(str);
        return sb.toString();
    }
}
