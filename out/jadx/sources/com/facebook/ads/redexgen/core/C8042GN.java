package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8042GN {
    public static byte[] A02;
    public static String[] A03 = {"dzuBgE9s0LFJQmHWqmsbDjHZoDONF0gP", "J6iOrW1", "90R0Iw1LOyQi3zvTIzvnIWu931qBE2zm", "4GptalUYKF4Tciga7NCIJ92BgFvhnZhd", "G6plhQrIB9CQIGPBrjH5j9IMBbkUgwP1", "Y7lPZ", "v9PXbz", "A"};
    public static final Pattern A04;
    public final C8145I4 A00 = new C8145I4();
    public final StringBuilder A01 = new StringBuilder();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 74);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A02 = new byte[]{Ascii.f52488RS, Utf8.REPLACEMENT_BYTE, Ascii.DC4, 94, 94, 7, 17, 1, 78, 112, 2, 69, 66, 111, 118, 112, 122, 124, 36, 59, 49, 66, 71, 59, 68, 51, 48, 59, 69, 68, 95, 92, 94, 86, 90, 79, 82, 72, 83, 89, Ascii.DLE, 94, 82, 81, 82, 79, 5, 8, Ascii.f52493VT, 3, 37, 41, 42, 41, 52, 52, 61, 60, 38, Ascii.DEL, 52, 51, Utf8.REPLACEMENT_BYTE, 59, 62, 43, 41, 32, 33, 59, 98, 60, 59, 54, 35, 42, 4, Ascii.f52480CR, Ascii.f52482FF, Ascii.SYN, 79, Ascii.NAK, 7, Ascii.f52493VT, 5, 10, Ascii.SYN, 85, 72, 93, 80, 85, 95, 99, 114, 111, 99, 58, 115, 114, 116, 120, 101, 118, 99, 126, 120, 121, 92, 71, 77, 76, 91, 69, 64, 71, 76, 53, 125};
    }

    static {
        A07();
        A04 = Pattern.compile(A01(11, 19, 83));
    }

    public static char A00(C8145I4 c8145i4, int i3) {
        return (char) c8145i4.A00[i3];
    }

    public static String A02(C8145I4 c8145i4) {
        int limit = c8145i4.A06();
        int iA07 = c8145i4.A07();
        char c3 = 0;
        while (limit < iA07 && c3 == 0) {
            int i3 = limit + 1;
            int position = c8145i4.A00[limit];
            int limit2 = (char) position;
            c3 = limit2 == 41 ? (char) 1 : (char) 0;
            limit = i3;
        }
        int position2 = c8145i4.A06();
        return c8145i4.A0S((limit - 1) - position2).trim();
    }

    public static String A03(C8145I4 c8145i4, StringBuilder sb) {
        sb.setLength(0);
        int iA06 = c8145i4.A06();
        int iA07 = c8145i4.A07();
        boolean z2 = false;
        while (iA06 < iA07 && !z2) {
            int position = c8145i4.A00[iA06];
            char c3 = (char) position;
            if ((c3 >= 'A' && c3 <= 'Z') || ((c3 >= 'a' && c3 <= 'z') || ((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                iA06++;
                sb.append(c3);
            } else {
                z2 = true;
            }
        }
        int position2 = c8145i4.A06();
        c8145i4.A0Z(iA06 - position2);
        return sb.toString();
    }

    public static String A04(C8145I4 c8145i4, StringBuilder sb) {
        A0A(c8145i4);
        if (c8145i4.A04() == 0) {
            if (A03[1].length() == 5) {
                throw new RuntimeException();
            }
            A03[1] = "";
            return null;
        }
        String strA03 = A03(c8145i4, sb);
        String strA01 = A01(0, 0, 30);
        if (!strA01.equals(strA03)) {
            return strA03;
        }
        String identifier = strA01 + ((char) c8145i4.A0E());
        return identifier;
    }

    public static String A05(C8145I4 c8145i4, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z2 = false;
        while (!z2) {
            int iA06 = c8145i4.A06();
            String token = A04(c8145i4, sb);
            if (token == null) {
                return null;
            }
            if (A01(118, 1, 74).equals(token) || A01(8, 1, 63).equals(token)) {
                c8145i4.A0Y(iA06);
                z2 = true;
            } else {
                sb2.append(token);
            }
        }
        return sb2.toString();
    }

    public static String A06(C8145I4 c8145i4, StringBuilder sb) {
        A0A(c8145i4);
        if (c8145i4.A04() < 5) {
            return null;
        }
        String strA0S = c8145i4.A0S(5);
        String cueSelector = A01(3, 5, 46);
        if (!cueSelector.equals(strA0S)) {
            return null;
        }
        int iA06 = c8145i4.A06();
        String token = A04(c8145i4, sb);
        if (token == null) {
            return null;
        }
        String cueSelector2 = A01(117, 1, 4);
        if (cueSelector2.equals(token)) {
            c8145i4.A0Y(iA06);
            String cueSelector3 = A01(0, 0, 30);
            return cueSelector3;
        }
        String target = null;
        String cueSelector4 = A01(0, 1, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        if (cueSelector4.equals(token)) {
            target = A02(c8145i4);
        }
        String token2 = A04(c8145i4, sb);
        String cueSelector5 = A01(1, 1, 92);
        if (!cueSelector5.equals(token2) || token2 == null) {
            return null;
        }
        return target;
    }

    private void A08(C8046GR c8046gr, String str) {
        if (A01(0, 0, 30).equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = A04.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c8046gr.A0K(matcher.group(1));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrA0l = AbstractC8161IK.A0l(str, A01(9, 2, 102));
        String str2 = strArrA0l[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            c8046gr.A0J(str2.substring(0, iIndexOf2));
            int voiceStartIndex = iIndexOf2 + 1;
            c8046gr.A0I(str2.substring(voiceStartIndex));
        } else {
            c8046gr.A0J(str2);
        }
        int voiceStartIndex2 = strArrA0l.length;
        if (voiceStartIndex2 > 1) {
            int voiceStartIndex3 = strArrA0l.length;
            c8046gr.A0L((String[]) Arrays.copyOfRange(strArrA0l, 1, voiceStartIndex3));
        }
    }

    public static void A09(C8145I4 c8145i4) {
        String line;
        do {
            line = c8145i4.A0P();
        } while (!TextUtils.isEmpty(line));
    }

    public static void A0A(C8145I4 c8145i4) {
        boolean skipping = true;
        while (c8145i4.A04() > 0 && skipping) {
            boolean skipping2 = A0D(c8145i4);
            if (!skipping2) {
                boolean skipping3 = A0C(c8145i4);
                if (!skipping3) {
                    skipping = false;
                }
            }
            skipping = true;
        }
    }

    public static void A0B(C8145I4 c8145i4, C8046GR c8046gr, StringBuilder sb) {
        A0A(c8145i4);
        String strA03 = A03(c8145i4, sb);
        String strA01 = A01(0, 0, 30);
        if (strA01.equals(strA03)) {
            return;
        }
        String strA02 = A01(2, 1, 100);
        String property = A04(c8145i4, sb);
        if (!strA02.equals(property)) {
            return;
        }
        A0A(c8145i4);
        String token = A05(c8145i4, sb);
        if (token == null || strA01.equals(token)) {
            return;
        }
        int iA06 = c8145i4.A06();
        String strA04 = A04(c8145i4, sb);
        String property2 = A01(8, 1, 63);
        if (!property2.equals(strA04)) {
            String property3 = A01(118, 1, 74);
            if (property3.equals(strA04)) {
                c8145i4.A0Y(iA06);
            } else {
                return;
            }
        }
        String property4 = A01(50, 5, 12);
        if (property4.equals(strA03)) {
            c8046gr.A0C(AbstractC8125Hk.A02(token));
            return;
        }
        String property5 = A01(30, 16, 119);
        if (property5.equals(strA03)) {
            c8046gr.A0B(AbstractC8125Hk.A02(token));
            return;
        }
        String property6 = A01(93, 15, 93);
        if (property6.equals(strA03)) {
            String property7 = A01(108, 9, 99);
            if (!property7.equals(token)) {
                return;
            }
            c8046gr.A0G(true);
            return;
        }
        String property8 = A01(55, 11, 24);
        if (property8.equals(strA03)) {
            c8046gr.A0D(token);
            return;
        }
        String property9 = A01(76, 11, 40);
        if (property9.equals(strA03)) {
            String property10 = A01(46, 4, 45);
            if (!property10.equals(token)) {
                return;
            }
            c8046gr.A0E(true);
            return;
        }
        String property11 = A01(66, 10, 5);
        if (!property11.equals(strA03)) {
            return;
        }
        String property12 = A01(87, 6, 118);
        if (!property12.equals(token)) {
            return;
        }
        c8046gr.A0F(true);
    }

    public static boolean A0C(C8145I4 c8145i4) {
        int iA06 = c8145i4.A06();
        int position = c8145i4.A07();
        byte[] bArr = c8145i4.A00;
        if (iA06 + 2 > position) {
            return false;
        }
        int limit = iA06 + 1;
        if (bArr[iA06] != 47) {
            return false;
        }
        int i3 = limit + 1;
        if (bArr[limit] != 42) {
            return false;
        }
        while (true) {
            int i4 = i3 + 1;
            if (A03[1].length() == 5) {
                throw new RuntimeException();
            }
            A03[3] = "qxUn1ZvzITFnnAGK8xWAc6HMiAJqKZWm";
            if (i4 < position) {
                int limit2 = i3 + 1;
                char skippedChar = (char) bArr[i3];
                if (skippedChar == '*') {
                    char skippedChar2 = bArr[limit2];
                    if (skippedChar2 == '/') {
                        position = limit2 + 1;
                        i3 = position;
                    }
                }
                i3 = limit2;
            } else {
                int position2 = position - c8145i4.A06();
                if (A03[0].charAt(24) == 83) {
                    throw new RuntimeException();
                }
                A03[1] = "Yz7L54LolwLHSdc7Qqu";
                c8145i4.A0Z(position2);
                return true;
            }
        }
    }

    public static boolean A0D(C8145I4 c8145i4) {
        switch (A00(c8145i4, c8145i4.A06())) {
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
                c8145i4.A0Z(1);
                return true;
            default:
                return false;
        }
    }

    public final C8046GR A0E(C8145I4 c8145i4) {
        String strA01;
        this.A01.setLength(0);
        int iA06 = c8145i4.A06();
        A09(c8145i4);
        C8145I4 c8145i5 = this.A00;
        byte[] bArr = c8145i4.A00;
        int initialInputPosition = c8145i4.A06();
        c8145i5.A0b(bArr, initialInputPosition);
        this.A00.A0Y(iA06);
        String strA06 = A06(this.A00, this.A01);
        if (strA06 != null) {
            if (A01(117, 1, 4).equals(A04(this.A00, this.A01))) {
                C8046GR c8046gr = new C8046GR();
                A08(c8046gr, strA06);
                String strA04 = null;
                boolean z2 = false;
                while (true) {
                    strA01 = A01(118, 1, 74);
                    if (z2) {
                        break;
                    }
                    int iA07 = this.A00.A06();
                    strA04 = A04(this.A00, this.A01);
                    z2 = strA04 == null || strA01.equals(strA04);
                    if (!z2) {
                        this.A00.A0Y(iA07);
                        A0B(this.A00, c8046gr, this.A01);
                    }
                }
                if (strA01.equals(strA04)) {
                    return c8046gr;
                }
                return null;
            }
        }
        return null;
    }
}
