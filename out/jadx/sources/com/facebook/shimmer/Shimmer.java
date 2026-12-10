package com.facebook.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class Shimmer {

    /* JADX INFO: renamed from: a */
    final float[] f69199a = new float[4];

    /* JADX INFO: renamed from: b */
    final int[] f69200b = new int[4];

    /* JADX INFO: renamed from: c */
    final RectF f69201c = new RectF();

    /* JADX INFO: renamed from: d */
    int f69202d = 0;

    /* JADX INFO: renamed from: e */
    int f69203e = -1;

    /* JADX INFO: renamed from: f */
    int f69204f = 1291845631;

    /* JADX INFO: renamed from: g */
    int f69205g = 0;

    /* JADX INFO: renamed from: h */
    int f69206h = 0;

    /* JADX INFO: renamed from: i */
    int f69207i = 0;

    /* JADX INFO: renamed from: j */
    float f69208j = 1.0f;

    /* JADX INFO: renamed from: k */
    float f69209k = 1.0f;

    /* JADX INFO: renamed from: l */
    float f69210l = 0.0f;

    /* JADX INFO: renamed from: m */
    float f69211m = 0.5f;

    /* JADX INFO: renamed from: n */
    float f69212n = 20.0f;

    /* JADX INFO: renamed from: o */
    boolean f69213o = true;

    /* JADX INFO: renamed from: p */
    boolean f69214p = true;

    /* JADX INFO: renamed from: q */
    boolean f69215q = true;

    /* JADX INFO: renamed from: r */
    int f69216r = -1;

    /* JADX INFO: renamed from: s */
    int f69217s = 1;

    /* JADX INFO: renamed from: t */
    long f69218t = 1000;

    /* JADX INFO: renamed from: u */
    long f69219u;

    /* JADX INFO: loaded from: classes14.dex */
    public static class AlphaHighlightBuilder extends Builder<AlphaHighlightBuilder> {
        public AlphaHighlightBuilder() {
            this.f69220a.f69215q = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.shimmer.Shimmer.Builder
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public AlphaHighlightBuilder mo61703d() {
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class Builder<T extends Builder<T>> {

        /* JADX INFO: renamed from: a */
        final Shimmer f69220a = new Shimmer();

        /* JADX INFO: renamed from: b */
        private static float m61705b(float f3, float f4, float f5) {
            return Math.min(f4, Math.max(f3, f5));
        }

        /* JADX INFO: renamed from: a */
        public Shimmer m61706a() {
            this.f69220a.m61700b();
            this.f69220a.m61701c();
            return this.f69220a;
        }

        /* JADX INFO: renamed from: c */
        Builder mo61707c(TypedArray typedArray) {
            if (typedArray.hasValue(R.styleable.f69182e)) {
                m61710g(typedArray.getBoolean(R.styleable.f69182e, this.f69220a.f69213o));
            }
            if (typedArray.hasValue(R.styleable.f69179b)) {
                m61708e(typedArray.getBoolean(R.styleable.f69179b, this.f69220a.f69214p));
            }
            if (typedArray.hasValue(R.styleable.f69180c)) {
                m61709f(typedArray.getFloat(R.styleable.f69180c, 0.3f));
            }
            if (typedArray.hasValue(R.styleable.f69190m)) {
                m61717n(typedArray.getFloat(R.styleable.f69190m, 1.0f));
            }
            if (typedArray.hasValue(R.styleable.f69186i)) {
                m61713j(typedArray.getInt(R.styleable.f69186i, (int) this.f69220a.f69218t));
            }
            if (typedArray.hasValue(R.styleable.f69193p)) {
                m61719p(typedArray.getInt(R.styleable.f69193p, this.f69220a.f69216r));
            }
            if (typedArray.hasValue(R.styleable.f69194q)) {
                m61720q(typedArray.getInt(R.styleable.f69194q, (int) this.f69220a.f69219u));
            }
            if (typedArray.hasValue(R.styleable.f69195r)) {
                m61721r(typedArray.getInt(R.styleable.f69195r, this.f69220a.f69217s));
            }
            if (typedArray.hasValue(R.styleable.f69184g)) {
                int i3 = typedArray.getInt(R.styleable.f69184g, this.f69220a.f69202d);
                if (i3 == 1) {
                    m61711h(1);
                } else if (i3 == 2) {
                    m61711h(2);
                } else if (i3 != 3) {
                    m61711h(0);
                } else {
                    m61711h(3);
                }
            }
            if (typedArray.hasValue(R.styleable.f69196s)) {
                if (typedArray.getInt(R.styleable.f69196s, this.f69220a.f69205g) != 1) {
                    m61722s(0);
                } else {
                    m61722s(1);
                }
            }
            if (typedArray.hasValue(R.styleable.f69185h)) {
                m61712i(typedArray.getFloat(R.styleable.f69185h, this.f69220a.f69211m));
            }
            if (typedArray.hasValue(R.styleable.f69188k)) {
                m61715l(typedArray.getDimensionPixelSize(R.styleable.f69188k, this.f69220a.f69206h));
            }
            if (typedArray.hasValue(R.styleable.f69187j)) {
                m61714k(typedArray.getDimensionPixelSize(R.styleable.f69187j, this.f69220a.f69207i));
            }
            if (typedArray.hasValue(R.styleable.f69192o)) {
                m61718o(typedArray.getFloat(R.styleable.f69192o, this.f69220a.f69210l));
            }
            if (typedArray.hasValue(R.styleable.f69198u)) {
                m61724u(typedArray.getFloat(R.styleable.f69198u, this.f69220a.f69208j));
            }
            if (typedArray.hasValue(R.styleable.f69189l)) {
                m61716m(typedArray.getFloat(R.styleable.f69189l, this.f69220a.f69209k));
            }
            if (typedArray.hasValue(R.styleable.f69197t)) {
                m61723t(typedArray.getFloat(R.styleable.f69197t, this.f69220a.f69212n));
            }
            return mo61703d();
        }

        /* JADX INFO: renamed from: d */
        protected abstract Builder mo61703d();

        /* JADX INFO: renamed from: e */
        public Builder m61708e(boolean z2) {
            this.f69220a.f69214p = z2;
            return mo61703d();
        }

        /* JADX INFO: renamed from: f */
        public Builder m61709f(float f3) {
            int iM61705b = (int) (m61705b(0.0f, 1.0f, f3) * 255.0f);
            Shimmer shimmer = this.f69220a;
            shimmer.f69204f = (iM61705b << 24) | (shimmer.f69204f & 16777215);
            return mo61703d();
        }

        /* JADX INFO: renamed from: g */
        public Builder m61710g(boolean z2) {
            this.f69220a.f69213o = z2;
            return mo61703d();
        }

        /* JADX INFO: renamed from: h */
        public Builder m61711h(int i3) {
            this.f69220a.f69202d = i3;
            return mo61703d();
        }

        /* JADX INFO: renamed from: i */
        public Builder m61712i(float f3) {
            if (f3 >= 0.0f) {
                this.f69220a.f69211m = f3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f3);
        }

        /* JADX INFO: renamed from: j */
        public Builder m61713j(long j3) {
            if (j3 >= 0) {
                this.f69220a.f69218t = j3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j3);
        }

        /* JADX INFO: renamed from: k */
        public Builder m61714k(int i3) {
            if (i3 >= 0) {
                this.f69220a.f69207i = i3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given invalid height: " + i3);
        }

        /* JADX INFO: renamed from: l */
        public Builder m61715l(int i3) {
            if (i3 >= 0) {
                this.f69220a.f69206h = i3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given invalid width: " + i3);
        }

        /* JADX INFO: renamed from: m */
        public Builder m61716m(float f3) {
            if (f3 >= 0.0f) {
                this.f69220a.f69209k = f3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f3);
        }

        /* JADX INFO: renamed from: n */
        public Builder m61717n(float f3) {
            int iM61705b = (int) (m61705b(0.0f, 1.0f, f3) * 255.0f);
            Shimmer shimmer = this.f69220a;
            shimmer.f69203e = (iM61705b << 24) | (shimmer.f69203e & 16777215);
            return mo61703d();
        }

        /* JADX INFO: renamed from: o */
        public Builder m61718o(float f3) {
            if (f3 >= 0.0f) {
                this.f69220a.f69210l = f3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f3);
        }

        /* JADX INFO: renamed from: p */
        public Builder m61719p(int i3) {
            this.f69220a.f69216r = i3;
            return mo61703d();
        }

        /* JADX INFO: renamed from: q */
        public Builder m61720q(long j3) {
            if (j3 >= 0) {
                this.f69220a.f69219u = j3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j3);
        }

        /* JADX INFO: renamed from: r */
        public Builder m61721r(int i3) {
            this.f69220a.f69217s = i3;
            return mo61703d();
        }

        /* JADX INFO: renamed from: s */
        public Builder m61722s(int i3) {
            this.f69220a.f69205g = i3;
            return mo61703d();
        }

        /* JADX INFO: renamed from: t */
        public Builder m61723t(float f3) {
            this.f69220a.f69212n = f3;
            return mo61703d();
        }

        /* JADX INFO: renamed from: u */
        public Builder m61724u(float f3) {
            if (f3 >= 0.0f) {
                this.f69220a.f69208j = f3;
                return mo61703d();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f3);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class ColorHighlightBuilder extends Builder<ColorHighlightBuilder> {
        public ColorHighlightBuilder() {
            this.f69220a.f69215q = false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.facebook.shimmer.Shimmer.Builder
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public ColorHighlightBuilder mo61707c(TypedArray typedArray) {
            super.mo61707c(typedArray);
            if (typedArray.hasValue(R.styleable.f69181d)) {
                m61727x(typedArray.getColor(R.styleable.f69181d, this.f69220a.f69204f));
            }
            if (typedArray.hasValue(R.styleable.f69191n)) {
                m61728y(typedArray.getColor(R.styleable.f69191n, this.f69220a.f69203e));
            }
            return mo61703d();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.shimmer.Shimmer.Builder
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public ColorHighlightBuilder mo61703d() {
            return this;
        }

        /* JADX INFO: renamed from: x */
        public ColorHighlightBuilder m61727x(int i3) {
            Shimmer shimmer = this.f69220a;
            shimmer.f69204f = (i3 & 16777215) | (shimmer.f69204f & (-16777216));
            return mo61703d();
        }

        /* JADX INFO: renamed from: y */
        public ColorHighlightBuilder m61728y(int i3) {
            this.f69220a.f69203e = i3;
            return mo61703d();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Shape {
    }

    Shimmer() {
    }

    /* JADX INFO: renamed from: a */
    int m61699a(int i3) {
        int i4 = this.f69207i;
        return i4 > 0 ? i4 : Math.round(this.f69209k * i3);
    }

    /* JADX INFO: renamed from: b */
    void m61700b() {
        if (this.f69205g != 1) {
            int[] iArr = this.f69200b;
            int i3 = this.f69204f;
            iArr[0] = i3;
            int i4 = this.f69203e;
            iArr[1] = i4;
            iArr[2] = i4;
            iArr[3] = i3;
            return;
        }
        int[] iArr2 = this.f69200b;
        int i5 = this.f69203e;
        iArr2[0] = i5;
        iArr2[1] = i5;
        int i6 = this.f69204f;
        iArr2[2] = i6;
        iArr2[3] = i6;
    }

    /* JADX INFO: renamed from: c */
    void m61701c() {
        if (this.f69205g != 1) {
            this.f69199a[0] = Math.max(((1.0f - this.f69210l) - this.f69211m) / 2.0f, 0.0f);
            this.f69199a[1] = Math.max(((1.0f - this.f69210l) - 0.001f) / 2.0f, 0.0f);
            this.f69199a[2] = Math.min(((this.f69210l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.f69199a[3] = Math.min(((this.f69210l + 1.0f) + this.f69211m) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.f69199a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.f69210l, 1.0f);
        this.f69199a[2] = Math.min(this.f69210l + this.f69211m, 1.0f);
        this.f69199a[3] = 1.0f;
    }

    /* JADX INFO: renamed from: d */
    int m61702d(int i3) {
        int i4 = this.f69206h;
        return i4 > 0 ? i4 : Math.round(this.f69208j * i3);
    }
}
