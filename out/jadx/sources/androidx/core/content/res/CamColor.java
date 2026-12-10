package androidx.core.content.res;

import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public class CamColor {

    /* JADX INFO: renamed from: a */
    private final float f35392a;

    /* JADX INFO: renamed from: b */
    private final float f35393b;

    /* JADX INFO: renamed from: c */
    private final float f35394c;

    /* JADX INFO: renamed from: d */
    private final float f35395d;

    /* JADX INFO: renamed from: e */
    private final float f35396e;

    /* JADX INFO: renamed from: f */
    private final float f35397f;

    /* JADX INFO: renamed from: g */
    private final float f35398g;

    /* JADX INFO: renamed from: h */
    private final float f35399h;

    /* JADX INFO: renamed from: i */
    private final float f35400i;

    CamColor(float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        this.f35392a = f3;
        this.f35393b = f4;
        this.f35394c = f5;
        this.f35395d = f6;
        this.f35396e = f7;
        this.f35397f = f8;
        this.f35398g = f9;
        this.f35399h = f10;
        this.f35400i = f11;
    }

    /* JADX INFO: renamed from: b */
    private static CamColor m26937b(float f3, float f4, float f5) {
        float f6 = 100.0f;
        float f7 = 1000.0f;
        CamColor camColor = null;
        float f8 = 1000.0f;
        float f9 = 0.0f;
        while (Math.abs(f9 - f6) > 0.01f) {
            float f10 = ((f6 - f9) / 2.0f) + f9;
            int iM26952p = m26940e(f10, f4, f3).m26952p();
            float fM26954b = CamUtils.m26954b(iM26952p);
            float fAbs = Math.abs(f5 - fM26954b);
            if (fAbs < 0.2f) {
                CamColor camColorM26938c = m26938c(iM26952p);
                float fM26944a = camColorM26938c.m26944a(m26940e(camColorM26938c.m26949k(), camColorM26938c.m26947i(), f3));
                if (fM26944a <= 1.0f) {
                    camColor = camColorM26938c;
                    f7 = fAbs;
                    f8 = fM26944a;
                }
            }
            if (f7 == 0.0f && f8 == 0.0f) {
                break;
            }
            if (fM26954b < f5) {
                f9 = f10;
            } else {
                f6 = f10;
            }
        }
        return camColor;
    }

    /* JADX INFO: renamed from: c */
    static CamColor m26938c(int i3) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        m26939d(i3, ViewingConditions.f35434k, fArr, fArr2);
        return new CamColor(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    /* JADX INFO: renamed from: d */
    static void m26939d(int i3, ViewingConditions viewingConditions, float[] fArr, float[] fArr2) {
        CamUtils.m26958f(i3, fArr2);
        float[][] fArr3 = CamUtils.f35401a;
        float f3 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f4 = fArr4[0] * f3;
        float f5 = fArr2[1];
        float f6 = f4 + (fArr4[1] * f5);
        float f7 = fArr2[2];
        float f8 = f6 + (fArr4[2] * f7);
        float[] fArr5 = fArr3[1];
        float f9 = (fArr5[0] * f3) + (fArr5[1] * f5) + (fArr5[2] * f7);
        float[] fArr6 = fArr3[2];
        float f10 = (f3 * fArr6[0]) + (f5 * fArr6[1]) + (f7 * fArr6[2]);
        float f11 = viewingConditions.m27060i()[0] * f8;
        float f12 = viewingConditions.m27060i()[1] * f9;
        float f13 = viewingConditions.m27060i()[2] * f10;
        float fPow = (float) Math.pow(((double) (viewingConditions.m27054c() * Math.abs(f11))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (viewingConditions.m27054c() * Math.abs(f12))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (viewingConditions.m27054c() * Math.abs(f13))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f11) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f12) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f13) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d3 = fSignum3;
        float f14 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d3)) / 11.0f;
        float f15 = ((float) (((double) (fSignum + fSignum2)) - (d3 * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = (((fSignum * 20.0f) + f16) + (21.0f * fSignum3)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f18 * viewingConditions.m27057f()) / viewingConditions.m27052a(), viewingConditions.m27053b() * viewingConditions.m27061j())) * 100.0f;
        float fM27053b = (4.0f / viewingConditions.m27053b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (viewingConditions.m27052a() + 4.0f) * viewingConditions.m27055d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, viewingConditions.m27056e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * viewingConditions.m27058g()) * viewingConditions.m27059h()) * ((float) Math.sqrt((f14 * f14) + (f15 * f15)))) / (f17 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fM27055d = viewingConditions.m27055d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * viewingConditions.m27053b()) / (viewingConditions.m27052a() + 4.0f))) * 50.0f;
        float f20 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fM27055d) + 1.0f)) * 43.85965f;
        double d4 = f19;
        float fCos = ((float) Math.cos(d4)) * fLog;
        float fSin = fLog * ((float) Math.sin(d4));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fM27053b;
            fArr[2] = fM27055d;
            fArr[3] = fSqrt2;
            fArr[4] = f20;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    /* JADX INFO: renamed from: e */
    private static CamColor m26940e(float f3, float f4, float f5) {
        return m26941f(f3, f4, f5, ViewingConditions.f35434k);
    }

    /* JADX INFO: renamed from: f */
    private static CamColor m26941f(float f3, float f4, float f5, ViewingConditions viewingConditions) {
        double d3 = ((double) f3) / 100.0d;
        float fM27053b = (4.0f / viewingConditions.m27053b()) * ((float) Math.sqrt(d3)) * (viewingConditions.m27052a() + 4.0f) * viewingConditions.m27055d();
        float fM27055d = f4 * viewingConditions.m27055d();
        float fSqrt = ((float) Math.sqrt(((f4 / ((float) Math.sqrt(d3))) * viewingConditions.m27053b()) / (viewingConditions.m27052a() + 4.0f))) * 50.0f;
        float f6 = (1.7f * f3) / ((0.007f * f3) + 1.0f);
        float fLog = ((float) Math.log((((double) fM27055d) * 0.0228d) + 1.0d)) * 43.85965f;
        double d4 = (3.1415927f * f5) / 180.0f;
        return new CamColor(f5, f4, f3, fM27053b, fM27055d, fSqrt, f6, fLog * ((float) Math.cos(d4)), fLog * ((float) Math.sin(d4)));
    }

    /* JADX INFO: renamed from: m */
    public static int m26942m(float f3, float f4, float f5) {
        return m26943n(f3, f4, f5, ViewingConditions.f35434k);
    }

    /* JADX INFO: renamed from: n */
    static int m26943n(float f3, float f4, float f5, ViewingConditions viewingConditions) {
        if (f4 < 1.0d || Math.round(f5) <= 0.0d || Math.round(f5) >= 100.0d) {
            return CamUtils.m26953a(f5);
        }
        float fMin = f3 < 0.0f ? 0.0f : Math.min(360.0f, f3);
        float f6 = f4;
        CamColor camColor = null;
        float f7 = 0.0f;
        boolean z2 = true;
        while (Math.abs(f7 - f4) >= 0.4f) {
            CamColor camColorM26937b = m26937b(fMin, f6, f5);
            if (!z2) {
                if (camColorM26937b == null) {
                    f4 = f6;
                } else {
                    f7 = f6;
                    camColor = camColorM26937b;
                }
                f6 = ((f4 - f7) / 2.0f) + f7;
            } else {
                if (camColorM26937b != null) {
                    return camColorM26937b.m26951o(viewingConditions);
                }
                f6 = ((f4 - f7) / 2.0f) + f7;
                z2 = false;
            }
        }
        return camColor == null ? CamUtils.m26953a(f5) : camColor.m26951o(viewingConditions);
    }

    /* JADX INFO: renamed from: a */
    float m26944a(CamColor camColor) {
        float fM26950l = m26950l() - camColor.m26950l();
        float fM26945g = m26945g() - camColor.m26945g();
        float fM26946h = m26946h() - camColor.m26946h();
        return (float) (Math.pow(Math.sqrt((fM26950l * fM26950l) + (fM26945g * fM26945g) + (fM26946h * fM26946h)), 0.63d) * 1.41d);
    }

    /* JADX INFO: renamed from: g */
    float m26945g() {
        return this.f35399h;
    }

    /* JADX INFO: renamed from: h */
    float m26946h() {
        return this.f35400i;
    }

    /* JADX INFO: renamed from: i */
    float m26947i() {
        return this.f35393b;
    }

    /* JADX INFO: renamed from: j */
    float m26948j() {
        return this.f35392a;
    }

    /* JADX INFO: renamed from: k */
    float m26949k() {
        return this.f35394c;
    }

    /* JADX INFO: renamed from: l */
    float m26950l() {
        return this.f35398g;
    }

    /* JADX INFO: renamed from: o */
    int m26951o(ViewingConditions viewingConditions) {
        float fPow = (float) Math.pow(((double) ((((double) m26947i()) == 0.0d || ((double) m26949k()) == 0.0d) ? 0.0f : m26947i() / ((float) Math.sqrt(((double) m26949k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, viewingConditions.m27056e()), 0.73d), 1.1111111111111112d);
        double dM26948j = (m26948j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dM26948j) + 3.8d)) * 0.25f;
        float fM27052a = viewingConditions.m27052a() * ((float) Math.pow(((double) m26949k()) / 100.0d, (1.0d / ((double) viewingConditions.m27053b())) / ((double) viewingConditions.m27061j())));
        float fM27058g = fCos * 3846.1538f * viewingConditions.m27058g() * viewingConditions.m27059h();
        float fM27057f = fM27052a / viewingConditions.m27057f();
        float fSin = (float) Math.sin(dM26948j);
        float fCos2 = (float) Math.cos(dM26948j);
        float f3 = (((0.305f + fM27057f) * 23.0f) * fPow) / (((fM27058g * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f4 = fCos2 * f3;
        float f5 = f3 * fSin;
        float f6 = fM27057f * 460.0f;
        float f7 = (((451.0f * f4) + f6) + (288.0f * f5)) / 1403.0f;
        float f8 = ((f6 - (891.0f * f4)) - (261.0f * f5)) / 1403.0f;
        float f9 = ((f6 - (f4 * 220.0f)) - (f5 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f7) * (100.0f / viewingConditions.m27054c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f7)) * 27.13d) / (400.0d - ((double) Math.abs(f7)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f8) * (100.0f / viewingConditions.m27054c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f8)) * 27.13d) / (400.0d - ((double) Math.abs(f8)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f9) * (100.0f / viewingConditions.m27054c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f9)) * 27.13d) / (400.0d - ((double) Math.abs(f9)))), 2.380952380952381d));
        float f10 = fSignum / viewingConditions.m27060i()[0];
        float f11 = fSignum2 / viewingConditions.m27060i()[1];
        float f12 = fSignum3 / viewingConditions.m27060i()[2];
        float[][] fArr = CamUtils.f35402b;
        float[] fArr2 = fArr[0];
        float f13 = (fArr2[0] * f10) + (fArr2[1] * f11) + (fArr2[2] * f12);
        float[] fArr3 = fArr[1];
        float f14 = (fArr3[0] * f10) + (fArr3[1] * f11) + (fArr3[2] * f12);
        float[] fArr4 = fArr[2];
        return ColorUtils.m27077d(f13, f14, (f10 * fArr4[0]) + (f11 * fArr4[1]) + (f12 * fArr4[2]));
    }

    /* JADX INFO: renamed from: p */
    int m26952p() {
        return m26951o(ViewingConditions.f35434k);
    }
}
