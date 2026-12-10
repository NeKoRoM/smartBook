package com.google.android.material.carousel;

import androidx.core.math.MathUtils;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes13.dex */
final class Arrangement {

    /* JADX INFO: renamed from: a */
    final int f82666a;

    /* JADX INFO: renamed from: b */
    float f82667b;

    /* JADX INFO: renamed from: c */
    int f82668c;

    /* JADX INFO: renamed from: d */
    int f82669d;

    /* JADX INFO: renamed from: e */
    float f82670e;

    /* JADX INFO: renamed from: f */
    float f82671f;

    /* JADX INFO: renamed from: g */
    final int f82672g;

    /* JADX INFO: renamed from: h */
    final float f82673h;

    Arrangement(int i3, float f3, float f4, float f5, int i4, float f6, int i5, float f7, int i6, float f8) {
        this.f82666a = i3;
        this.f82667b = MathUtils.m27401a(f3, f4, f5);
        this.f82668c = i4;
        this.f82670e = f6;
        this.f82669d = i5;
        this.f82671f = f7;
        this.f82672g = i6;
        m75448d(f8, f4, f5, f7);
        this.f82673h = m75446b(f7);
    }

    /* JADX INFO: renamed from: a */
    private float m75445a(float f3, int i3, float f4, int i4, int i5) {
        if (i3 <= 0) {
            f4 = 0.0f;
        }
        float f5 = i4 / 2.0f;
        return (f3 - ((i3 + f5) * f4)) / (i5 + f5);
    }

    /* JADX INFO: renamed from: b */
    private float m75446b(float f3) {
        if (m75450g()) {
            return Math.abs(f3 - this.f82671f) * this.f82666a;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: c */
    static Arrangement m75447c(float f3, float f4, float f5, float f6, int[] iArr, float f7, int[] iArr2, float f8, int[] iArr3) {
        Arrangement arrangement = null;
        int i3 = 1;
        for (int i4 : iArr3) {
            int length = iArr2.length;
            int i5 = 0;
            while (i5 < length) {
                int i6 = iArr2[i5];
                int length2 = iArr.length;
                int i7 = 0;
                while (i7 < length2) {
                    int i8 = i7;
                    int i9 = length2;
                    int i10 = i5;
                    int i11 = length;
                    Arrangement arrangement2 = new Arrangement(i3, f4, f5, f6, iArr[i7], f7, i6, f8, i4, f3);
                    if (arrangement == null || arrangement2.f82673h < arrangement.f82673h) {
                        if (arrangement2.f82673h == 0.0f) {
                            return arrangement2;
                        }
                        arrangement = arrangement2;
                    }
                    i3++;
                    i7 = i8 + 1;
                    length2 = i9;
                    i5 = i10;
                    length = i11;
                }
                i5++;
            }
        }
        return arrangement;
    }

    /* JADX INFO: renamed from: d */
    private void m75448d(float f3, float f4, float f5, float f6) {
        float fM75449f = f3 - m75449f();
        int i3 = this.f82668c;
        if (i3 > 0 && fM75449f > 0.0f) {
            float f7 = this.f82667b;
            this.f82667b = f7 + Math.min(fM75449f / i3, f5 - f7);
        } else if (i3 > 0 && fM75449f < 0.0f) {
            float f8 = this.f82667b;
            this.f82667b = f8 + Math.max(fM75449f / i3, f4 - f8);
        }
        int i4 = this.f82668c;
        float f9 = i4 > 0 ? this.f82667b : 0.0f;
        this.f82667b = f9;
        float fM75445a = m75445a(f3, i4, f9, this.f82669d, this.f82672g);
        this.f82671f = fM75445a;
        float f10 = (this.f82667b + fM75445a) / 2.0f;
        this.f82670e = f10;
        int i5 = this.f82669d;
        if (i5 <= 0 || fM75445a == f6) {
            return;
        }
        float f11 = (f6 - fM75445a) * this.f82672g;
        float fMin = Math.min(Math.abs(f11), f10 * 0.1f * i5);
        if (f11 > 0.0f) {
            this.f82670e -= fMin / this.f82669d;
            this.f82671f += fMin / this.f82672g;
        } else {
            this.f82670e += fMin / this.f82669d;
            this.f82671f -= fMin / this.f82672g;
        }
    }

    /* JADX INFO: renamed from: f */
    private float m75449f() {
        return (this.f82671f * this.f82672g) + (this.f82670e * this.f82669d) + (this.f82667b * this.f82668c);
    }

    /* JADX INFO: renamed from: g */
    private boolean m75450g() {
        int i3 = this.f82672g;
        if (i3 <= 0 || this.f82668c <= 0 || this.f82669d <= 0) {
            return i3 <= 0 || this.f82668c <= 0 || this.f82671f > this.f82667b;
        }
        float f3 = this.f82671f;
        float f4 = this.f82670e;
        return f3 > f4 && f4 > this.f82667b;
    }

    /* JADX INFO: renamed from: e */
    int m75451e() {
        return this.f82668c + this.f82669d + this.f82672g;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f82666a + ", smallCount=" + this.f82668c + ", smallSize=" + this.f82667b + ", mediumCount=" + this.f82669d + ", mediumSize=" + this.f82670e + ", largeCount=" + this.f82672g + ", largeSize=" + this.f82671f + ", cost=" + this.f82673h + C14170v8.i.f104248e;
    }
}
