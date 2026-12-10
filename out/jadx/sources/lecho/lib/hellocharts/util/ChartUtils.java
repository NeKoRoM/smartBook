package lecho.lib.hellocharts.util;

import android.graphics.Color;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ChartUtils {

    /* JADX INFO: renamed from: a */
    public static final int f183414a = Color.parseColor("#DFDFDF");

    /* JADX INFO: renamed from: b */
    public static final int f183415b = Color.parseColor("#DDDDDD");

    /* JADX INFO: renamed from: c */
    public static final int f183416c;

    /* JADX INFO: renamed from: d */
    public static final int f183417d;

    /* JADX INFO: renamed from: e */
    public static final int f183418e;

    /* JADX INFO: renamed from: f */
    public static final int f183419f;

    /* JADX INFO: renamed from: g */
    public static final int f183420g;

    /* JADX INFO: renamed from: h */
    public static final int[] f183421h;

    /* JADX INFO: renamed from: i */
    private static int f183422i;

    static {
        int color = Color.parseColor("#33B5E5");
        f183416c = color;
        int color2 = Color.parseColor("#AA66CC");
        f183417d = color2;
        int color3 = Color.parseColor("#99CC00");
        f183418e = color3;
        int color4 = Color.parseColor("#FFBB33");
        f183419f = color4;
        int color5 = Color.parseColor("#FF4444");
        f183420g = color5;
        f183421h = new int[]{color, color2, color3, color4, color5};
        f183422i = 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m161141a(int i3) {
        float[] fArr = new float[3];
        int iAlpha = Color.alpha(i3);
        Color.colorToHSV(i3, fArr);
        fArr[1] = Math.min(fArr[1] * 1.1f, 1.0f);
        fArr[2] = fArr[2] * 0.9f;
        int iHSVToColor = Color.HSVToColor(fArr);
        return Color.argb(iAlpha, Color.red(iHSVToColor), Color.green(iHSVToColor), Color.blue(iHSVToColor));
    }

    /* JADX INFO: renamed from: b */
    public static int m161142b(float f3, int i3) {
        if (i3 == 0) {
            return 0;
        }
        return (int) ((i3 * f3) + 0.5f);
    }

    /* JADX INFO: renamed from: c */
    public static int m161143c(float f3, int i3) {
        if (i3 == 0) {
            return 0;
        }
        return (int) ((i3 * f3) + 0.5f);
    }
}
