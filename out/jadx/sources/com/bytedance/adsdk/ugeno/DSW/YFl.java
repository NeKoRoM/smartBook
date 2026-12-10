package com.bytedance.adsdk.ugeno.DSW;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class YFl {

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.DSW.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C28261YFl {

        /* JADX INFO: renamed from: Sg */
        public int[] f63445Sg;
        public GradientDrawable.Orientation YFl;

        /* JADX INFO: renamed from: tN */
        public float[] f63446tN;
    }

    public static GradientDrawable.Orientation AlY(String str) {
        try {
            int i3 = str.contains("deg") ? Integer.parseInt(str.substring(0, str.length() - 3).trim()) : Integer.parseInt(str);
            if (i3 == 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (i3 == 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (i3 == 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            if (i3 == 135) {
                return GradientDrawable.Orientation.TL_BR;
            }
            return i3 == 45 ? GradientDrawable.Orientation.BL_TR : GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static C28261YFl m56479Sg(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strSubstring = str.substring(str.indexOf("(") + 1, str.lastIndexOf(")"));
        if (TextUtils.isEmpty(strSubstring)) {
            return null;
        }
        int iYFl = YFl(strSubstring, '%');
        int iIndexOf = strSubstring.indexOf(StringUtils.COMMA);
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        C28261YFl c28261YFl = new C28261YFl();
        c28261YFl.YFl = AlY(strSubstring2);
        String strSubstring3 = strSubstring.substring(iIndexOf + 1);
        int[] iArr = new int[iYFl];
        float[] fArr = new float[iYFl];
        for (int i3 = 0; i3 < iYFl; i3++) {
            int iIndexOf2 = strSubstring3.indexOf("%");
            String strTrim = strSubstring3.substring(0, iIndexOf2 + 1).trim();
            int iIndexOf3 = (strTrim.contains("rgba") ? strTrim.indexOf(")") : strTrim.indexOf(" ")) + 1;
            iArr[i3] = YFl(strTrim.substring(0, iIndexOf3).trim());
            fArr[i3] = C5843tN.YFl(strTrim.substring(iIndexOf3, strTrim.indexOf("%")).trim(), 0.0f) / 100.0f;
            int i4 = iIndexOf2 + 2;
            if (strSubstring3.length() <= i4) {
                break;
            }
            strSubstring3 = strSubstring3.substring(i4);
        }
        c28261YFl.f63445Sg = iArr;
        c28261YFl.f63446tN = fArr;
        return c28261YFl;
    }

    public static int YFl(String str) {
        return YFl(str, -16777216);
    }

    public static int YFl(String str, char c3) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            if (str.charAt(i4) == c3) {
                i3++;
            }
        }
        return i3;
    }

    public static int YFl(String str, int i3) {
        if (TextUtils.isEmpty(str)) {
            return i3;
        }
        if (str.equals(C14170v8.h.f104156T)) {
            return 0;
        }
        if (str.charAt(0) == '#' && str.length() == 4) {
            StringBuilder sb = new StringBuilder("#");
            char[] charArray = str.toCharArray();
            for (int i4 = 1; i4 < charArray.length; i4++) {
                sb.append(charArray[i4]);
                sb.append(charArray[i4]);
            }
            return Color.parseColor(sb.toString());
        }
        if (str.charAt(0) == '#' && str.length() == 7) {
            return Color.parseColor(str);
        }
        if (str.charAt(0) == '#' && str.length() == 9) {
            return Color.parseColor(str);
        }
        if (!str.startsWith("rgba")) {
            return -16777216;
        }
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.indexOf(")")).split(StringUtils.COMMA);
        if (strArrSplit == null || strArrSplit.length != 4) {
            return i3;
        }
        return (((int) ((Float.parseFloat(strArrSplit[3]) * 255.0f) + 0.5f)) << 24) | (((int) Float.parseFloat(strArrSplit[0])) << 16) | (((int) Float.parseFloat(strArrSplit[1])) << 8) | ((int) Float.parseFloat(strArrSplit[2]));
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m56480tN(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("linear-gradient");
    }
}
