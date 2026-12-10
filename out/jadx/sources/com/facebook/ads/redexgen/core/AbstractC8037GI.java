package com.facebook.ads.redexgen.core;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GI */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8037GI {
    public static byte[] A00;
    public static String[] A01 = {"FufaAEcqYi1G7tiijYXUMT1veLHgs7nM", "iBdN4E7Slakzgwn7FAnIqO8NtqRonFIN", "cJ", "z4EdrUWrkzDfAPCtqZZYbP8SuccPnYZi", "8CSpdghdkgfGizDgmfFGVsRmRhkb", "CNVa6zzE1fySGY8Zp9tznCkCxd92", "W5FsCsCjtAZQtW2uBDEVk9oMyFLBYPtt", "48tj3wwOhdWyPbi2sJTO0tcPxvbWxPx7"};

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 35);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{85, Ascii.DC4, 19, 52, 96, 106, 74, 96, 106, 86, 45, 4, 81, 117, 61, 79, 1, 0, 80, 38};
    }

    static {
        A03();
    }

    public static C8041GM A00(C8041GM c8041gm, String[] strArr, Map<String, C8041GM> map) {
        if (c8041gm == null && strArr == null) {
            return null;
        }
        int i3 = 0;
        if (c8041gm == null && strArr.length == 1) {
            return map.get(strArr[0]);
        }
        if (c8041gm == null && strArr.length > 1) {
            C8041GM c8041gm2 = new C8041GM();
            int length = strArr.length;
            while (i3 < length) {
                c8041gm2.A0E(map.get(strArr[i3]));
                i3++;
            }
            return c8041gm2;
        }
        if (c8041gm != null && strArr != null && strArr.length == 1) {
            return c8041gm.A0E(map.get(strArr[0]));
        }
        if (c8041gm != null && strArr != null) {
            int length2 = strArr.length;
            String[] strArr2 = A01;
            if (strArr2[1].charAt(22) != strArr2[3].charAt(22)) {
                throw new RuntimeException();
            }
            A01[6] = "ngOgRnx5U34GWisnu9p9YQLiRsQ4UNda";
            if (length2 > 1) {
                int length3 = strArr.length;
                while (i3 < length3) {
                    c8041gm.A0E(map.get(strArr[i3]));
                    i3++;
                }
                return c8041gm;
            }
        }
        return c8041gm;
    }

    public static String A02(String str) {
        String strA01 = A01(1, 2, 58);
        String strA02 = A01(0, 1, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        String strReplaceAll = str.replaceAll(strA01, strA02);
        String out = A01(4, 5, 99);
        String strReplaceAll2 = strReplaceAll.replaceAll(out, strA02);
        String strA03 = A01(3, 1, 55);
        String strReplaceAll3 = strReplaceAll2.replaceAll(strA02, strA03);
        String out2 = A01(9, 11, 46);
        return strReplaceAll3.replaceAll(out2, strA03);
    }

    public static void A04(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0) {
            char cCharAt = spannableStringBuilder.charAt(length);
            String[] strArr = A01;
            String str = strArr[4];
            String str2 = strArr[5];
            int length2 = str.length();
            int position = str2.length();
            if (length2 == position) {
                A01[2] = "jH";
                if (cCharAt != ' ') {
                    break;
                } else {
                    length--;
                }
            } else {
                throw new RuntimeException();
            }
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }

    public static void A05(SpannableStringBuilder spannableStringBuilder, int i3, int i4, C8041GM c8041gm) {
        if (c8041gm.A07() != -1) {
            spannableStringBuilder.setSpan(new StyleSpan(c8041gm.A07()), i3, i4, 33);
        }
        boolean zA0P = c8041gm.A0P();
        String[] strArr = A01;
        if (strArr[7].charAt(14) != strArr[0].charAt(14)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[7] = "GiKke0o7duIHnZiFD13wbUhxGmBWK7Wf";
        strArr2[0] = "qc1VlaTFR3Amkvik8bEsaJqvap8peqhx";
        if (zA0P) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (c8041gm.A0Q()) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (c8041gm.A0O()) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(c8041gm.A05()), i3, i4, 33);
        }
        if (c8041gm.A0N()) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(c8041gm.A04()), i3, i4, 33);
        }
        if (c8041gm.A0L() != null) {
            spannableStringBuilder.setSpan(new TypefaceSpan(c8041gm.A0L()), i3, i4, 33);
        }
        if (c8041gm.A08() != null) {
            spannableStringBuilder.setSpan(new AlignmentSpan.Standard(c8041gm.A08()), i3, i4, 33);
        }
        switch (c8041gm.A06()) {
            case 1:
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) c8041gm.A03(), true), i3, i4, 33);
                return;
            case 2:
                spannableStringBuilder.setSpan(new RelativeSizeSpan(c8041gm.A03()), i3, i4, 33);
                return;
            case 3:
                spannableStringBuilder.setSpan(new RelativeSizeSpan(c8041gm.A03() / 100.0f), i3, i4, 33);
                return;
            default:
                return;
        }
    }
}
