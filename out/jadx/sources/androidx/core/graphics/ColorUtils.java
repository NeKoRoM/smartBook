package androidx.core.graphics;

import android.graphics.Color;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
public final class ColorUtils {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f35480a = new ThreadLocal();

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Color m27089a(Color color, Color color2) {
            if (!Objects.equals(color.getModel(), color2.getModel())) {
                throw new IllegalArgumentException("Color models must match (" + color.getModel() + " vs. " + color2.getModel() + ")");
            }
            if (!Objects.equals(color2.getColorSpace(), color.getColorSpace())) {
                color = color.convert(color2.getColorSpace());
            }
            float[] components = color.getComponents();
            float[] components2 = color2.getComponents();
            float fAlpha = color.alpha();
            float fAlpha2 = color2.alpha() * (1.0f - fAlpha);
            int componentCount = color2.getComponentCount() - 1;
            float f3 = fAlpha + fAlpha2;
            components2[componentCount] = f3;
            if (f3 > 0.0f) {
                fAlpha /= f3;
                fAlpha2 /= f3;
            }
            for (int i3 = 0; i3 < componentCount; i3++) {
                components2[i3] = (components[i3] * fAlpha) + (components2[i3] * fAlpha2);
            }
            return Color.valueOf(components2, color2.getColorSpace());
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m27074a(float[] fArr) {
        int iRound;
        int iRound2;
        int iRound3;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[2];
        float fAbs = (1.0f - Math.abs((f5 * 2.0f) - 1.0f)) * f4;
        float f6 = f5 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f3 / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f3) / 60) {
            case 0:
                iRound = Math.round((fAbs + f6) * 255.0f);
                iRound2 = Math.round((fAbs2 + f6) * 255.0f);
                iRound3 = Math.round(f6 * 255.0f);
                break;
            case 1:
                iRound = Math.round((fAbs2 + f6) * 255.0f);
                iRound2 = Math.round((fAbs + f6) * 255.0f);
                iRound3 = Math.round(f6 * 255.0f);
                break;
            case 2:
                iRound = Math.round(f6 * 255.0f);
                iRound2 = Math.round((fAbs + f6) * 255.0f);
                iRound3 = Math.round((fAbs2 + f6) * 255.0f);
                break;
            case 3:
                iRound = Math.round(f6 * 255.0f);
                iRound2 = Math.round((fAbs2 + f6) * 255.0f);
                iRound3 = Math.round((fAbs + f6) * 255.0f);
                break;
            case 4:
                iRound = Math.round((fAbs2 + f6) * 255.0f);
                iRound2 = Math.round(f6 * 255.0f);
                iRound3 = Math.round((fAbs + f6) * 255.0f);
                break;
            case 5:
            case 6:
                iRound = Math.round((fAbs + f6) * 255.0f);
                iRound2 = Math.round(f6 * 255.0f);
                iRound3 = Math.round((fAbs2 + f6) * 255.0f);
                break;
            default:
                iRound3 = 0;
                iRound = 0;
                iRound2 = 0;
                break;
        }
        return Color.rgb(m27086m(iRound, 0, 255), m27086m(iRound2, 0, 255), m27086m(iRound3, 0, 255));
    }

    /* JADX INFO: renamed from: b */
    public static void m27075b(int i3, int i4, int i5, float[] fArr) {
        float f3;
        float fAbs;
        float f4 = i3 / 255.0f;
        float f5 = i4 / 255.0f;
        float f6 = i5 / 255.0f;
        float fMax = Math.max(f4, Math.max(f5, f6));
        float fMin = Math.min(f4, Math.min(f5, f6));
        float f7 = fMax - fMin;
        float f8 = (fMax + fMin) / 2.0f;
        if (fMax == fMin) {
            f3 = 0.0f;
            fAbs = 0.0f;
        } else {
            if (fMax == f4) {
                f3 = ((f5 - f6) / f7) % 6.0f;
            } else {
                f3 = fMax == f5 ? ((f6 - f4) / f7) + 2.0f : 4.0f + ((f4 - f5) / f7);
            }
            fAbs = f7 / (1.0f - Math.abs((2.0f * f8) - 1.0f));
        }
        float f9 = (f3 * 60.0f) % 360.0f;
        if (f9 < 0.0f) {
            f9 += 360.0f;
        }
        fArr[0] = m27085l(f9, 0.0f, 360.0f);
        fArr[1] = m27085l(fAbs, 0.0f, 1.0f);
        fArr[2] = m27085l(f8, 0.0f, 1.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m27076c(int i3, int i4, int i5, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d3 = ((double) i3) / 255.0d;
        double dPow = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = ((double) i4) / 255.0d;
        double dPow2 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        double d5 = ((double) i5) / 255.0d;
        double dPow3 = d5 < 0.04045d ? d5 / 12.92d : Math.pow((d5 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    /* JADX INFO: renamed from: d */
    public static int m27077d(double d3, double d4, double d5) {
        double d6 = (((3.2406d * d3) + ((-1.5372d) * d4)) + ((-0.4986d) * d5)) / 100.0d;
        double d7 = ((((-0.9689d) * d3) + (1.8758d * d4)) + (0.0415d * d5)) / 100.0d;
        double d8 = (((0.0557d * d3) + ((-0.204d) * d4)) + (1.057d * d5)) / 100.0d;
        return Color.rgb(m27086m((int) Math.round((d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d) * 255.0d), 0, 255), m27086m((int) Math.round((d7 > 0.0031308d ? (Math.pow(d7, 0.4166666666666667d) * 1.055d) - 0.055d : d7 * 12.92d) * 255.0d), 0, 255), m27086m((int) Math.round((d8 > 0.0031308d ? (Math.pow(d8, 0.4166666666666667d) * 1.055d) - 0.055d : 12.92d * d8) * 255.0d), 0, 255));
    }

    /* JADX INFO: renamed from: e */
    public static int m27078e(int i3, int i4, float f3) {
        float f4 = 1.0f - f3;
        return Color.argb((int) ((Color.alpha(i3) * f4) + (Color.alpha(i4) * f3)), (int) ((Color.red(i3) * f4) + (Color.red(i4) * f3)), (int) ((Color.green(i3) * f4) + (Color.green(i4) * f3)), (int) ((Color.blue(i3) * f4) + (Color.blue(i4) * f3)));
    }

    /* JADX INFO: renamed from: f */
    public static double m27079f(int i3) {
        double[] dArrM27087n = m27087n();
        m27081h(i3, dArrM27087n);
        return dArrM27087n[1] / 100.0d;
    }

    /* JADX INFO: renamed from: g */
    public static void m27080g(int i3, float[] fArr) {
        m27075b(Color.red(i3), Color.green(i3), Color.blue(i3), fArr);
    }

    /* JADX INFO: renamed from: h */
    public static void m27081h(int i3, double[] dArr) {
        m27076c(Color.red(i3), Color.green(i3), Color.blue(i3), dArr);
    }

    /* JADX INFO: renamed from: i */
    private static int m27082i(int i3, int i4) {
        return 255 - (((255 - i4) * (255 - i3)) / 255);
    }

    /* JADX INFO: renamed from: j */
    public static int m27083j(int i3, int i4) {
        int iAlpha = Color.alpha(i4);
        int iAlpha2 = Color.alpha(i3);
        int iM27082i = m27082i(iAlpha2, iAlpha);
        return Color.argb(iM27082i, m27084k(Color.red(i3), iAlpha2, Color.red(i4), iAlpha, iM27082i), m27084k(Color.green(i3), iAlpha2, Color.green(i4), iAlpha, iM27082i), m27084k(Color.blue(i3), iAlpha2, Color.blue(i4), iAlpha, iM27082i));
    }

    /* JADX INFO: renamed from: k */
    private static int m27084k(int i3, int i4, int i5, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        return (((i3 * 255) * i4) + ((i5 * i6) * (255 - i4))) / (i7 * 255);
    }

    /* JADX INFO: renamed from: l */
    private static float m27085l(float f3, float f4, float f5) {
        return f3 < f4 ? f4 : Math.min(f3, f5);
    }

    /* JADX INFO: renamed from: m */
    private static int m27086m(int i3, int i4, int i5) {
        return i3 < i4 ? i4 : Math.min(i3, i5);
    }

    /* JADX INFO: renamed from: n */
    private static double[] m27087n() {
        ThreadLocal threadLocal = f35480a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    /* JADX INFO: renamed from: o */
    public static int m27088o(int i3, int i4) {
        if (i4 < 0 || i4 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i3 & 16777215) | (i4 << 24);
    }
}
