package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: classes3.dex */
public class Keyframe<T> {

    /* JADX INFO: renamed from: a */
    private final LottieComposition f51824a;

    /* JADX INFO: renamed from: b */
    public final Object f51825b;

    /* JADX INFO: renamed from: c */
    public Object f51826c;

    /* JADX INFO: renamed from: d */
    public final Interpolator f51827d;

    /* JADX INFO: renamed from: e */
    public final Interpolator f51828e;

    /* JADX INFO: renamed from: f */
    public final Interpolator f51829f;

    /* JADX INFO: renamed from: g */
    public final float f51830g;

    /* JADX INFO: renamed from: h */
    public Float f51831h;

    /* JADX INFO: renamed from: i */
    private float f51832i;

    /* JADX INFO: renamed from: j */
    private float f51833j;

    /* JADX INFO: renamed from: k */
    private int f51834k;

    /* JADX INFO: renamed from: l */
    private int f51835l;

    /* JADX INFO: renamed from: m */
    private float f51836m;

    /* JADX INFO: renamed from: n */
    private float f51837n;

    /* JADX INFO: renamed from: o */
    public PointF f51838o;

    /* JADX INFO: renamed from: p */
    public PointF f51839p;

    public Keyframe(LottieComposition lottieComposition, Object obj, Object obj2, Interpolator interpolator, float f3, Float f4) {
        this.f51832i = -3987645.8f;
        this.f51833j = -3987645.8f;
        this.f51834k = 784923401;
        this.f51835l = 784923401;
        this.f51836m = Float.MIN_VALUE;
        this.f51837n = Float.MIN_VALUE;
        this.f51838o = null;
        this.f51839p = null;
        this.f51824a = lottieComposition;
        this.f51825b = obj;
        this.f51826c = obj2;
        this.f51827d = interpolator;
        this.f51828e = null;
        this.f51829f = null;
        this.f51830g = f3;
        this.f51831h = f4;
    }

    public Keyframe(LottieComposition lottieComposition, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f3, Float f4) {
        this.f51832i = -3987645.8f;
        this.f51833j = -3987645.8f;
        this.f51834k = 784923401;
        this.f51835l = 784923401;
        this.f51836m = Float.MIN_VALUE;
        this.f51837n = Float.MIN_VALUE;
        this.f51838o = null;
        this.f51839p = null;
        this.f51824a = lottieComposition;
        this.f51825b = obj;
        this.f51826c = obj2;
        this.f51827d = null;
        this.f51828e = interpolator;
        this.f51829f = interpolator2;
        this.f51830g = f3;
        this.f51831h = f4;
    }

    protected Keyframe(LottieComposition lottieComposition, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f3, Float f4) {
        this.f51832i = -3987645.8f;
        this.f51833j = -3987645.8f;
        this.f51834k = 784923401;
        this.f51835l = 784923401;
        this.f51836m = Float.MIN_VALUE;
        this.f51837n = Float.MIN_VALUE;
        this.f51838o = null;
        this.f51839p = null;
        this.f51824a = lottieComposition;
        this.f51825b = obj;
        this.f51826c = obj2;
        this.f51827d = interpolator;
        this.f51828e = interpolator2;
        this.f51829f = interpolator3;
        this.f51830g = f3;
        this.f51831h = f4;
    }

    public Keyframe(Object obj) {
        this.f51832i = -3987645.8f;
        this.f51833j = -3987645.8f;
        this.f51834k = 784923401;
        this.f51835l = 784923401;
        this.f51836m = Float.MIN_VALUE;
        this.f51837n = Float.MIN_VALUE;
        this.f51838o = null;
        this.f51839p = null;
        this.f51824a = null;
        this.f51825b = obj;
        this.f51826c = obj;
        this.f51827d = null;
        this.f51828e = null;
        this.f51829f = null;
        this.f51830g = Float.MIN_VALUE;
        this.f51831h = Float.valueOf(Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public boolean m44366a(float f3) {
        return f3 >= m44370e() && f3 < m44367b();
    }

    /* JADX INFO: renamed from: b */
    public float m44367b() {
        if (this.f51824a == null) {
            return 1.0f;
        }
        if (this.f51837n == Float.MIN_VALUE) {
            if (this.f51831h == null) {
                this.f51837n = 1.0f;
            } else {
                this.f51837n = m44370e() + ((this.f51831h.floatValue() - this.f51830g) / this.f51824a.m43605e());
            }
        }
        return this.f51837n;
    }

    /* JADX INFO: renamed from: c */
    public float m44368c() {
        if (this.f51833j == -3987645.8f) {
            this.f51833j = ((Float) this.f51826c).floatValue();
        }
        return this.f51833j;
    }

    /* JADX INFO: renamed from: d */
    public int m44369d() {
        if (this.f51835l == 784923401) {
            this.f51835l = ((Integer) this.f51826c).intValue();
        }
        return this.f51835l;
    }

    /* JADX INFO: renamed from: e */
    public float m44370e() {
        LottieComposition lottieComposition = this.f51824a;
        if (lottieComposition == null) {
            return 0.0f;
        }
        if (this.f51836m == Float.MIN_VALUE) {
            this.f51836m = (this.f51830g - lottieComposition.m43616p()) / this.f51824a.m43605e();
        }
        return this.f51836m;
    }

    /* JADX INFO: renamed from: f */
    public float m44371f() {
        if (this.f51832i == -3987645.8f) {
            this.f51832i = ((Float) this.f51825b).floatValue();
        }
        return this.f51832i;
    }

    /* JADX INFO: renamed from: g */
    public int m44372g() {
        if (this.f51834k == 784923401) {
            this.f51834k = ((Integer) this.f51825b).intValue();
        }
        return this.f51834k;
    }

    /* JADX INFO: renamed from: h */
    public boolean m44373h() {
        return this.f51827d == null && this.f51828e == null && this.f51829f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f51825b + ", endValue=" + this.f51826c + ", startFrame=" + this.f51830g + ", endFrame=" + this.f51831h + ", interpolator=" + this.f51827d + '}';
    }
}
