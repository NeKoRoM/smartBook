package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.z */
/* JADX INFO: loaded from: classes6.dex */
public class C16528z {

    /* JADX INFO: renamed from: a */
    private static final String f123655a = "z";

    /* JADX INFO: renamed from: b */
    private static Map<Character, Character> f123656b;

    /* JADX INFO: renamed from: c */
    private static Map<Character, Character> f123657c;

    /* JADX INFO: renamed from: d */
    private static byte[] f123658d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52492US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: e */
    private static char[] f123659e = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    static {
        HashMap map = new HashMap();
        f123656b = map;
        map.put('v', 'A');
        f123656b.put('S', 'B');
        f123656b.put('o', 'C');
        f123656b.put('a', 'D');
        f123656b.put('j', 'E');
        f123656b.put('c', 'F');
        f123656b.put('7', 'G');
        f123656b.put('d', 'H');
        f123656b.put('R', 'I');
        f123656b.put('z', 'J');
        f123656b.put('p', 'K');
        f123656b.put('W', 'L');
        f123656b.put('i', 'M');
        f123656b.put('f', 'N');
        f123656b.put('G', 'O');
        f123656b.put('y', 'P');
        f123656b.put('N', 'Q');
        f123656b.put('x', 'R');
        f123656b.put('Z', 'S');
        f123656b.put('n', 'T');
        f123656b.put('V', 'U');
        f123656b.put('5', 'V');
        f123656b.put('k', 'W');
        f123656b.put('+', 'X');
        f123656b.put('D', 'Y');
        f123656b.put('H', 'Z');
        f123656b.put('L', 'a');
        f123656b.put('Y', 'b');
        f123656b.put('h', 'c');
        f123656b.put('J', 'd');
        f123656b.put('4', 'e');
        f123656b.put('6', 'f');
        f123656b.put('l', 'g');
        f123656b.put('t', 'h');
        f123656b.put('0', 'i');
        f123656b.put('U', 'j');
        f123656b.put('3', 'k');
        f123656b.put('Q', 'l');
        f123656b.put('r', 'm');
        f123656b.put('g', 'n');
        f123656b.put('E', 'o');
        f123656b.put('u', 'p');
        f123656b.put('q', 'q');
        f123656b.put('8', 'r');
        f123656b.put('s', 's');
        f123656b.put('w', 't');
        f123656b.put('/', 'u');
        f123656b.put('X', 'v');
        f123656b.put('M', 'w');
        f123656b.put('e', 'x');
        f123656b.put('B', 'y');
        f123656b.put('A', 'z');
        f123656b.put('T', '0');
        f123656b.put('2', '1');
        f123656b.put('F', '2');
        f123656b.put('b', '3');
        f123656b.put('9', '4');
        f123656b.put('P', '5');
        f123656b.put('1', '6');
        f123656b.put('O', '7');
        f123656b.put('I', '8');
        f123656b.put('K', '9');
        f123656b.put('m', '+');
        f123656b.put('C', '/');
        HashMap map2 = new HashMap();
        f123657c = map2;
        map2.put('A', 'v');
        f123657c.put('B', 'S');
        f123657c.put('C', 'o');
        f123657c.put('D', 'a');
        f123657c.put('E', 'j');
        f123657c.put('F', 'c');
        f123657c.put('G', '7');
        f123657c.put('H', 'd');
        f123657c.put('I', 'R');
        f123657c.put('J', 'z');
        f123657c.put('K', 'p');
        f123657c.put('L', 'W');
        f123657c.put('M', 'i');
        f123657c.put('N', 'f');
        f123657c.put('O', 'G');
        f123657c.put('P', 'y');
        f123657c.put('Q', 'N');
        f123657c.put('R', 'x');
        f123657c.put('S', 'Z');
        f123657c.put('T', 'n');
        f123657c.put('U', 'V');
        f123657c.put('V', '5');
        f123657c.put('W', 'k');
        f123657c.put('X', '+');
        f123657c.put('Y', 'D');
        f123657c.put('Z', 'H');
        f123657c.put('a', 'L');
        f123657c.put('b', 'Y');
        f123657c.put('c', 'h');
        f123657c.put('d', 'J');
        f123657c.put('e', '4');
        f123657c.put('f', '6');
        f123657c.put('g', 'l');
        f123657c.put('h', 't');
        f123657c.put('i', '0');
        f123657c.put('j', 'U');
        f123657c.put('k', '3');
        f123657c.put('l', 'Q');
        f123657c.put('m', 'r');
        f123657c.put('n', 'g');
        f123657c.put('o', 'E');
        f123657c.put('p', 'u');
        f123657c.put('q', 'q');
        f123657c.put('r', '8');
        f123657c.put('s', 's');
        f123657c.put('t', 'w');
        f123657c.put('u', '/');
        f123657c.put('v', 'X');
        f123657c.put('w', 'M');
        f123657c.put('x', 'e');
        f123657c.put('y', 'B');
        f123657c.put('z', 'A');
        f123657c.put('0', 'T');
        f123657c.put('1', '2');
        f123657c.put('2', 'F');
        f123657c.put('3', 'b');
        f123657c.put('4', '9');
        f123657c.put('5', 'P');
        f123657c.put('6', '1');
        f123657c.put('7', 'O');
        f123657c.put('8', 'I');
        f123657c.put('9', 'K');
        f123657c.put('+', 'm');
        f123657c.put('/', 'C');
    }

    private C16528z() {
    }

    /* JADX INFO: renamed from: a */
    public static String m113184a(String str) {
        return C16490ag.m112973a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m113185b(String str) {
        return TextUtils.isEmpty(str) ? "" : C16490ag.m112975b(str);
    }
}
