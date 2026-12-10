package com.facebook.ads.redexgen.core;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13864o6;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8051GW {
    public static byte[] A01;
    public static String[] A02 = {"l", "0bXtqnK7VrdXD0OF7yjeOhZXwD", "4DjlIcJyMhOrx13zbyn9Ua1RUzJozfx0", "beOSLAv7e2KhfeXoZ7t1Cc5ewaJxOMdg", "GNaumKrLUMzUxNnx56k9DhfmMoIfnfS2", "0kngC87KKeD1AW87c5HXBxKU7GMyFl67", "rK5XcwzMLXV02PJ3vhhpqELTOW5ZlmlZ", "bQ0kVf6GKUjzG3PLoijh7NiGkCWFuG9r"};
    public static final Pattern A03;
    public static final Pattern A04;
    public final StringBuilder A00 = new StringBuilder();

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 80);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A01 = new byte[]{116, -53, -115, -65, -13, -22, -62, -42, -64, -47, -65, -13, -22, -62, -64, -99, -43, -63, -47, -10, -2, -23, -12, -15, -20, -88, -23, -12, -15, -17, -10, -11, -19, -10, -4, -88, -2, -23, -12, -3, -19, -62, -88, -31, 6, Ascii.f52490SO, -7, 4, 1, -4, -72, -7, 6, -5, 0, 7, 10, -72, Ascii.f52490SO, -7, 4, Ascii.f52480CR, -3, -46, -72, Ascii.f52480CR, 37, 35, 42, 42, 35, 40, 33, -38, Ascii.f52483FS, Ascii.ESC, Ascii.f52488RS, -38, Ascii.f52484GS, 47, Ascii.f52492US, -38, 45, Ascii.f52492US, 46, 46, 35, 40, 33, -12, -38, -57, -33, -35, -28, -28, -35, -30, -37, -108, -41, -23, -39, -108, -21, -35, -24, -36, -108, -42, -43, -40, -108, -36, -39, -43, -40, -39, -26, -82, -108, -79, -54, -57, -54, -53, -45, -54, 124, -65, -47, -63, 124, -49, -63, -48, -48, -59, -54, -61, 124, 3, 17, Ascii.f52490SO, 34, 32, 32, -17, 33, 17, -4, Ascii.f52480CR, Ascii.f52488RS, Ascii.f52492US, 17, Ascii.f52488RS, -6, -65, -5, -51, -4, -54, -108, -56, -65, -105, -107, -56, -33, -105, -103, -103, -86, -56, -33, -105, -108, -56, -65, -105, -107, -108, -102, -106, -107, -85, -112, -8, 3, 0, -2, 5, -10, 2, 5, 47, Ascii.f52480CR, -45, -43, -34, -28, -43, -30, 50, 59, 49, -26, -13, 5, 43, 41, 48, 49, 52, 43, 48, 41, -30, 55, 48, 53, 55, 50, 50, 49, 52, 54, 39, 38, -30, 39, 48, 54, 43, 54, 59, -4, -30, -23, -24, -27, -38, -25, -32, -57, -64, -63, -49, 54, 51, 56, 47, -36, -28, -30, -34, -39, -39, -31, -38, -66, -78, -61, -64, 46, 45, 49, 39, 50, 39, 45, 44, -13, -22, -24, -23, -11, 45, 35, 52, Ascii.f52492US, -59, -58, -77, -60, -58, Ascii.f52480CR, -51};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 13
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final boolean A0G(C8145I4 c8145i4, C8048GT c8048gt, List<C8046GR> list) {
        String strA0P = c8145i4.A0P();
        if (strA0P == null) {
            return false;
        }
        Matcher matcher = A03.matcher(strA0P);
        if (matcher.matches()) {
            return A0F(null, matcher, c8145i4, c8048gt, this.A00, list);
        }
        String strA0P2 = c8145i4.A0P();
        if (strA0P2 == null) {
            return false;
        }
        Matcher matcher2 = A03.matcher(strA0P2);
        if (!matcher2.matches()) {
            return false;
        }
        String strTrim = strA0P.trim();
        StringBuilder sb = this.A00;
        if (A02[0].length() == 11) {
            throw new RuntimeException();
        }
        A02[0] = "E";
        return A0F(strTrim, matcher2, c8145i4, c8048gt, sb, list);
    }

    static {
        A05();
        A03 = Pattern.compile(A03(161, 26, 28));
        A04 = Pattern.compile(A03(3, 12, 71));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    public static int A00(String str) {
        byte b3;
        switch (str.hashCode()) {
            case -1364013995:
                if (!str.equals(A03(197, 6, 32))) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1074341483:
                if (!str.equals(A03(254, 6, 37))) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 100571:
                if (!str.equals(A03(InterfaceC13347c3.c.b.f99505d, 3, 125))) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 109757538:
                if (!str.equals(A03(281, 5, 2))) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return 0;
            case 1:
            case 2:
                return 1;
            case 3:
                return 2;
            default:
                Log.w(A03(141, 15, 92), A03(43, 22, 72) + str);
                return Integer.MIN_VALUE;
        }
    }

    public static int A01(String str, int i3) {
        int iIndexOf = str.indexOf(62, i3);
        if (iIndexOf == -1) {
            int index = str.length();
            return index;
        }
        int index2 = iIndexOf + 1;
        return index2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x0101  */
    /* JADX WARN: Code duplicated, block: B:37:0x0104  */
    /* JADX WARN: Code duplicated, block: B:39:0x0107  */
    /* JADX WARN: Code duplicated, block: B:41:0x011d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0125  */
    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    public static Layout.Alignment A02(String str) {
        byte b3;
        Layout.Alignment alignment;
        String[] strArr;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals(A03(197, 6, 32))) {
                    b3 = 2;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        strArr = A02;
                        if (strArr[6].charAt(12) != strArr[4].charAt(12)) {
                            A02[7] = "bCR9WkA6eyEV4h8trRpw719hZYlamBiM";
                            return alignment;
                        }
                        A02[5] = "enxKCq4Pqw8aEUUsiy7ukDSLGbRSz6QP";
                        return alignment;
                    case 2:
                    case 3:
                        return Layout.Alignment.ALIGN_CENTER;
                    case 4:
                    case 5:
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    default:
                        Log.w(A03(141, 15, 92), A03(18, 25, 56) + str);
                        return null;
                }
            case -1074341483:
                if (str.equals(A03(254, 6, 37))) {
                    b3 = 3;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        strArr = A02;
                        if (strArr[6].charAt(12) != strArr[4].charAt(12)) {
                            A02[7] = "bCR9WkA6eyEV4h8trRpw719hZYlamBiM";
                            return alignment;
                        }
                        A02[5] = "enxKCq4Pqw8aEUUsiy7ukDSLGbRSz6QP";
                        return alignment;
                    case 2:
                    case 3:
                        return Layout.Alignment.ALIGN_CENTER;
                    case 4:
                    case 5:
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    default:
                        Log.w(A03(141, 15, 92), A03(18, 25, 56) + str);
                        return null;
                }
            case 100571:
                if (A02[3].charAt(28) == '7') {
                    throw new RuntimeException();
                }
                String[] strArr2 = A02;
                strArr2[1] = "7PGZJ1YTnIpz1MnKNXjKJKx4R3";
                strArr2[2] = "v8hq3OpfXgDX55q9kK7jSczfm00DK5LT";
                if (str.equals(A03(InterfaceC13347c3.c.b.f99505d, 3, 125))) {
                    b3 = 4;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        strArr = A02;
                        if (strArr[6].charAt(12) != strArr[4].charAt(12)) {
                            A02[7] = "bCR9WkA6eyEV4h8trRpw719hZYlamBiM";
                            return alignment;
                        }
                        A02[5] = "enxKCq4Pqw8aEUUsiy7ukDSLGbRSz6QP";
                        return alignment;
                    case 2:
                    case 3:
                        return Layout.Alignment.ALIGN_CENTER;
                    case 4:
                    case 5:
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    default:
                        Log.w(A03(141, 15, 92), A03(18, 25, 56) + str);
                        return null;
                }
            case 3317767:
                if (A02[3].charAt(28) != '7') {
                    A02[7] = "bkmUT4CvzUSZ7MhYtPFhflsXwwbbKral";
                    if (str.equals(A03(244, 4, 11))) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                } else {
                    A02[3] = "0qLNhA3ZG3Ha7BOLINyaeyfMkN7XRdZP";
                    if (str.equals(A03(244, 3, 7))) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                }
                switch (b3) {
                    case 0:
                    case 1:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        strArr = A02;
                        if (strArr[6].charAt(12) != strArr[4].charAt(12)) {
                            A02[7] = "bCR9WkA6eyEV4h8trRpw719hZYlamBiM";
                            return alignment;
                        }
                        A02[5] = "enxKCq4Pqw8aEUUsiy7ukDSLGbRSz6QP";
                        return alignment;
                    case 2:
                    case 3:
                        return Layout.Alignment.ALIGN_CENTER;
                    case 4:
                    case 5:
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    default:
                        Log.w(A03(141, 15, 92), A03(18, 25, 56) + str);
                        return null;
                }
            case 108511772:
                String[] strArr3 = A02;
                if (strArr3[1].length() != strArr3[2].length()) {
                    String[] strArr4 = A02;
                    strArr4[1] = "OGE6p5hpKBtmmL4TatKRm53Fks";
                    strArr4[2] = "qQEY3lTQZErqF7rGXeP5Tr8yA96t3tim";
                    if (str.equals(A03(272, 5, 49))) {
                        b3 = 5;
                    } else {
                        b3 = -1;
                    }
                    switch (b3) {
                        case 0:
                        case 1:
                            alignment = Layout.Alignment.ALIGN_NORMAL;
                            strArr = A02;
                            if (strArr[6].charAt(12) != strArr[4].charAt(12)) {
                                A02[7] = "bCR9WkA6eyEV4h8trRpw719hZYlamBiM";
                                return alignment;
                            }
                            A02[5] = "enxKCq4Pqw8aEUUsiy7ukDSLGbRSz6QP";
                            return alignment;
                        case 2:
                        case 3:
                            return Layout.Alignment.ALIGN_CENTER;
                        case 4:
                        case 5:
                            return Layout.Alignment.ALIGN_OPPOSITE;
                        default:
                            Log.w(A03(141, 15, 92), A03(18, 25, 56) + str);
                            return null;
                    }
                }
                throw new RuntimeException();
            case 109757538:
                if (str.equals(A03(281, 5, 2))) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        strArr = A02;
                        if (strArr[6].charAt(12) != strArr[4].charAt(12)) {
                            A02[7] = "bCR9WkA6eyEV4h8trRpw719hZYlamBiM";
                            return alignment;
                        }
                        A02[5] = "enxKCq4Pqw8aEUUsiy7ukDSLGbRSz6QP";
                        return alignment;
                    case 2:
                    case 3:
                        return Layout.Alignment.ALIGN_CENTER;
                    case 4:
                    case 5:
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    default:
                        Log.w(A03(141, 15, 92), A03(18, 25, 56) + str);
                        return null;
                }
            default:
                b3 = -1;
                switch (b3) {
                    case 0:
                    case 1:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        strArr = A02;
                        if (strArr[6].charAt(12) != strArr[4].charAt(12)) {
                            A02[7] = "bCR9WkA6eyEV4h8trRpw719hZYlamBiM";
                            return alignment;
                        }
                        A02[5] = "enxKCq4Pqw8aEUUsiy7ukDSLGbRSz6QP";
                        return alignment;
                    case 2:
                    case 3:
                        return Layout.Alignment.ALIGN_CENTER;
                    case 4:
                    case 5:
                        return Layout.Alignment.ALIGN_OPPOSITE;
                    default:
                        Log.w(A03(141, 15, 92), A03(18, 25, 56) + str);
                        return null;
                }
        }
    }

    public static String A04(String str) {
        String strTrim = str.trim();
        if (!strTrim.isEmpty()) {
            return AbstractC8161IK.A0m(strTrim, A03(156, 5, 79))[0];
        }
        String[] strArr = A02;
        if (strArr[1].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        A02[5] = "42liCGy7Kchgdz7EhWQaYXlXohgkwLqz";
        return null;
    }

    public static void A06(SpannableStringBuilder spannableStringBuilder, C8046GR c8046gr, int i3, int i4) {
        if (c8046gr == null) {
            return;
        }
        int iA08 = c8046gr.A08();
        if (A02[5].charAt(4) != 'C') {
            throw new RuntimeException();
        }
        String[] strArr = A02;
        strArr[6] = "VsLQDcA6s0fbGy4oRFjLDoSCdNYz0JtP";
        strArr[4] = "T1bcli7rjR90dcoQEJFyzT2kGGWOMofL";
        if (iA08 != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(c8046gr.A08()), i3, i4, 33);
        }
        if (c8046gr.A0O()) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (c8046gr.A0P()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (c8046gr.A0N()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(c8046gr.A06()), i3, i4, 33);
        }
        if (c8046gr.A0M()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(c8046gr.A05()), i3, i4, 33);
        }
        if (c8046gr.A0H() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(c8046gr.A0H()), i3, i4, 33);
        }
        if (c8046gr.A0A() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(c8046gr.A0A()), i3, i4, 33);
        }
        switch (c8046gr.A07()) {
            case 1:
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) c8046gr.A04(), true), i3, i4, 33);
                return;
            case 2:
                spannableStringBuilder.setSpan(new RelativeSizeSpan(c8046gr.A04()), i3, i4, 33);
                return;
            case 3:
                spannableStringBuilder.setSpan(new RelativeSizeSpan(c8046gr.A04() / 100.0f), i3, i4, 33);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public static void A07(String str, SpannableStringBuilder spannableStringBuilder) {
        byte b3;
        switch (str.hashCode()) {
            case 3309:
                if (!str.equals(A03(InterfaceC13347c3.c.b.f99508g, 2, 47))) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 3464:
                if (!str.equals(A03(252, 2, 32))) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 96708:
                if (!str.equals(A03(PsExtractor.AUDIO_STREAM, 3, 69))) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 3374865:
                if (!str.equals(A03(260, 4, 0))) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                spannableStringBuilder.append('<');
                break;
            case 1:
                spannableStringBuilder.append('>');
                break;
            case 2:
                spannableStringBuilder.append(' ');
                break;
            case 3:
                spannableStringBuilder.append('&');
                break;
            default:
                Log.w(A03(141, 15, 92), A03(209, 31, IronSourceConstants.FIRST_INSTANCE_RESULT) + str + A03(16, 2, 74));
                break;
        }
    }

    public static void A08(String str, C8048GT c8048gt) {
        String name = A03(141, 15, 92);
        Matcher matcher = A04.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            try {
                if (A03(248, 4, 122).equals(strGroup)) {
                    A09(strGroup2, c8048gt);
                } else if (A03(187, 5, 71).equals(strGroup)) {
                    c8048gt.A0B(A02(strGroup2));
                } else if (A03(264, 8, InterfaceC13347c3.d.b.f99517h).equals(strGroup)) {
                    A0A(strGroup2, c8048gt);
                } else if (A03(277, 4, 106).equals(strGroup)) {
                    c8048gt.A05(AbstractC8052GX.A00(strGroup2));
                } else {
                    Log.w(name, A03(121, 20, 12) + strGroup + A03(15, 1, 19) + strGroup2);
                }
            } catch (NumberFormatException unused) {
                Log.w(name, A03(65, 26, 106) + matcher.group());
            }
        }
    }

    public static void A09(String str, C8048GT c8048gt) throws NumberFormatException {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            c8048gt.A06(A00(str.substring(iIndexOf + 1)));
            str = str.substring(0, iIndexOf);
        } else {
            c8048gt.A06(Integer.MIN_VALUE);
        }
        if (str.endsWith(A03(2, 1, 24))) {
            c8048gt.A03(AbstractC8052GX.A00(str)).A07(0);
            return;
        }
        int commaIndex = Integer.parseInt(str);
        if (commaIndex < 0) {
            commaIndex--;
        }
        c8048gt.A03(commaIndex).A07(1);
    }

    public static void A0A(String str, C8048GT c8048gt) throws NumberFormatException {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            int commaIndex = iIndexOf + 1;
            c8048gt.A08(A00(str.substring(commaIndex)));
            str = str.substring(0, iIndexOf);
        } else {
            c8048gt.A08(Integer.MIN_VALUE);
        }
        c8048gt.A04(AbstractC8052GX.A00(str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf A[LOOP:0: B:35:0x00cd->B:36:0x00cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:4:0x0011  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017 A[RETURN] */
    public static void A0B(String str, C8049GU c8049gu, SpannableStringBuilder spannableStringBuilder, List<C8046GR> list, List<C8050GV> list2) {
        int start;
        int styleMatchesCount;
        int end;
        int i3 = c8049gu.A00;
        int i4 = spannableStringBuilder.length();
        String str2 = c8049gu.A01;
        int start2 = str2.hashCode();
        switch (start2) {
            case 0:
                if (str2.equals(A03(0, 0, 62))) {
                    start = 6;
                } else {
                    start = -1;
                }
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                for (end = 0; end < styleMatchesCount; end++) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
            case 98:
                if (str2.equals(A03(195, 1, 125))) {
                    start = 0;
                } else {
                    start = -1;
                }
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                while (end < styleMatchesCount) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
            case 99:
                if (str2.equals(A03(196, 1, 90))) {
                    start = 3;
                } else {
                    start = -1;
                }
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                while (end < styleMatchesCount) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
            case 105:
                String[] strArr = A02;
                String str3 = strArr[1];
                String str4 = strArr[2];
                int end2 = str3.length();
                int start3 = str4.length();
                if (end2 == start3) {
                    throw new RuntimeException();
                }
                A02[7] = "bxBhnpp4r3F9KkdBNWptBBHUc7fuMdsj";
                if (str2.equals(A03(208, 1, 76))) {
                    start = 1;
                } else {
                    start = -1;
                }
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                while (end < styleMatchesCount) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
            case 117:
                if (str2.equals(A03(286, 1, 72))) {
                    start = 2;
                } else {
                    start = -1;
                }
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                while (end < styleMatchesCount) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
            case 118:
                if (str2.equals(A03(287, 1, 7))) {
                    start = 5;
                } else {
                    start = -1;
                }
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                while (end < styleMatchesCount) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
            case 3314158:
                if (str2.equals(A03(PsExtractor.VIDEO_STREAM_MASK, 4, 41))) {
                    start = 4;
                } else {
                    start = -1;
                }
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                while (end < styleMatchesCount) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
            default:
                start = -1;
                switch (start) {
                    case 0:
                        spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, 33);
                        break;
                    case 1:
                        spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, 33);
                        break;
                    case 2:
                        spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        break;
                    default:
                        return;
                }
                list2.clear();
                A0D(list, str, c8049gu, list2);
                styleMatchesCount = list2.size();
                while (end < styleMatchesCount) {
                    A06(spannableStringBuilder, list2.get(end).A01, i3, i4);
                }
                return;
        }
    }

    public static void A0C(String str, String str2, C8048GT c8048gt, List<C8046GR> list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int iA01 = 0;
        while (iA01 < str2.length()) {
            char cCharAt = str2.charAt(iA01);
            switch (cCharAt) {
                case C24020c9.f164484K /* 38 */:
                    int spaceEndIndex = str2.indexOf(59, iA01 + 1);
                    int iIndexOf = str2.indexOf(32, iA01 + 1);
                    if (spaceEndIndex == -1) {
                        spaceEndIndex = iIndexOf;
                    } else if (iIndexOf != -1) {
                        spaceEndIndex = Math.min(spaceEndIndex, iIndexOf);
                    }
                    if (spaceEndIndex != -1) {
                        A07(str2.substring(iA01 + 1, spaceEndIndex), spannableStringBuilder);
                        if (spaceEndIndex == iIndexOf) {
                            spannableStringBuilder.append((CharSequence) A03(1, 1, 91));
                        }
                        iA01 = spaceEndIndex + 1;
                    } else {
                        spannableStringBuilder.append(cCharAt);
                        iA01++;
                    }
                    break;
                case C13864o6.f102389f /* 60 */:
                    if (iA01 + 1 >= str2.length()) {
                        iA01++;
                    } else {
                        int i3 = iA01;
                        boolean z2 = str2.charAt(i3 + 1) == '/';
                        iA01 = A01(str2, i3 + 1);
                        boolean z3 = str2.charAt(iA01 + (-2)) == '/';
                        String fullTagExpression = str2.substring((z2 ? 2 : 1) + i3, z3 ? iA01 - 2 : iA01 - 1);
                        String strA04 = A04(fullTagExpression);
                        if (strA04 == null) {
                            continue;
                        } else {
                            boolean zA0E = A0E(strA04);
                            if (A02[7].charAt(0) != 'b') {
                                throw new RuntimeException();
                            }
                            A02[5] = "hEv4CEbT3Ty4Wl9Tcg95bymjL25J8k7D";
                            if (zA0E) {
                                if (z2) {
                                    while (!arrayDeque.isEmpty()) {
                                        C8049GU c8049gu = (C8049GU) arrayDeque.pop();
                                        A0B(str, c8049gu, spannableStringBuilder, list, arrayList);
                                        if (c8049gu.A01.equals(strA04)) {
                                        }
                                        break;
                                    }
                                } else if (!z3) {
                                    arrayDeque.push(C8049GU.A01(fullTagExpression, spannableStringBuilder.length()));
                                }
                            }
                        }
                    }
                    break;
                default:
                    spannableStringBuilder.append(cCharAt);
                    iA01++;
                    break;
            }
        }
        while (!arrayDeque.isEmpty()) {
            A0B(str, (C8049GU) arrayDeque.pop(), spannableStringBuilder, list, arrayList);
        }
        A0B(str, C8049GU.A00(), spannableStringBuilder, list, arrayList);
        c8048gt.A0C(spannableStringBuilder);
    }

    public static void A0D(List<C8046GR> list, String str, C8049GU c8049gu, List<C8050GV> list2) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            C8046GR c8046gr = list.get(i3);
            int i4 = c8046gr.A09(str, c8049gu.A01, c8049gu.A03, c8049gu.A02);
            if (i4 > 0) {
                list2.add(new C8050GV(i4, c8046gr));
            }
        }
        Collections.sort(list2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d A[RETURN] */
    public static boolean A0E(String str) {
        byte b3;
        switch (str.hashCode()) {
            case 98:
                if (str.equals(A03(195, 1, 125))) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return true;
                    default:
                        return false;
                }
            case 99:
                if (str.equals(A03(196, 1, 90))) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return true;
                    default:
                        return false;
                }
            case 105:
                if (str.equals(A03(208, 1, 76))) {
                    b3 = 2;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return true;
                    default:
                        return false;
                }
            case 117:
                if (A02[0].length() != 11) {
                    A02[0] = "TB71hBx7ht8z";
                    if (str.equals(A03(286, 1, 72))) {
                        b3 = 4;
                    } else {
                        b3 = -1;
                    }
                    switch (b3) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            return true;
                        default:
                            return false;
                    }
                }
                throw new RuntimeException();
            case 118:
                if (str.equals(A03(287, 1, 7))) {
                    b3 = 5;
                } else {
                    b3 = -1;
                }
                switch (b3) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return true;
                    default:
                        return false;
                }
            case 3314158:
                if (A02[3].charAt(28) != '7') {
                    String[] strArr = A02;
                    strArr[1] = "3MdATCvstDHTUNUzCjQVNt1ukZ";
                    strArr[2] = "71LSpmQiAj9rYHqnoAGWnfkbV1NfksJ2";
                    if (str.equals(A03(PsExtractor.VIDEO_STREAM_MASK, 4, 41))) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                    switch (b3) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            return true;
                        default:
                            return false;
                    }
                }
                throw new RuntimeException();
            default:
                b3 = -1;
                switch (b3) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return true;
                    default:
                        return false;
                }
        }
    }

    public static boolean A0F(String str, Matcher matcher, C8145I4 c8145i4, C8048GT c8048gt, StringBuilder sb, List<C8046GR> list) {
        try {
            c8048gt.A0A(AbstractC8052GX.A01(matcher.group(1))).A09(AbstractC8052GX.A01(matcher.group(2)));
            A08(matcher.group(3), c8048gt);
            sb.setLength(0);
            while (true) {
                String strA0P = c8145i4.A0P();
                if (!TextUtils.isEmpty(strA0P)) {
                    int length = sb.length();
                    if (A02[0].length() == 11) {
                        throw new RuntimeException();
                    }
                    A02[0] = "L6eB6jb6lgXv7JHHOjxuHI";
                    if (length > 0) {
                        sb.append(A03(0, 1, 26));
                    }
                    sb.append(strA0P.trim());
                } else {
                    A0C(str, sb.toString(), c8048gt, list);
                    return true;
                }
            }
        } catch (NumberFormatException unused) {
            Log.w(A03(141, 15, 92), A03(91, 30, 36) + matcher.group());
            return false;
        }
    }
}
