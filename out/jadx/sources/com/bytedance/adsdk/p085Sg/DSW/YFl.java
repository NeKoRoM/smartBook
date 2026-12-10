package com.bytedance.adsdk.p085Sg.DSW;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.component.sdk.annotation.FloatRange;

/* JADX INFO: loaded from: classes10.dex */
public class YFl<T> {
    public final Interpolator AlY;
    public Float DSW;

    /* JADX INFO: renamed from: EH */
    private float f62969EH;

    /* JADX INFO: renamed from: GA */
    private int f62970GA;
    public PointF NjR;

    /* JADX INFO: renamed from: Sg */
    public T f62971Sg;
    public final T YFl;
    private float YoT;

    /* JADX INFO: renamed from: eT */
    private float f62972eT;

    /* JADX INFO: renamed from: nc */
    private final DSW f62973nc;
    private int pDU;
    public PointF qsH;
    private float rkt;

    /* JADX INFO: renamed from: tN */
    public final Interpolator f62974tN;

    /* JADX INFO: renamed from: vc */
    public final float f62975vc;

    /* JADX INFO: renamed from: wN */
    public final Interpolator f62976wN;

    public YFl(DSW dsw, T t2, T t3, Interpolator interpolator, float f3, Float f4) {
        this.f62972eT = -3987645.8f;
        this.YoT = -3987645.8f;
        this.f62970GA = 784923401;
        this.pDU = 784923401;
        this.f62969EH = Float.MIN_VALUE;
        this.rkt = Float.MIN_VALUE;
        this.qsH = null;
        this.NjR = null;
        this.f62973nc = dsw;
        this.YFl = t2;
        this.f62971Sg = t3;
        this.f62974tN = interpolator;
        this.AlY = null;
        this.f62976wN = null;
        this.f62975vc = f3;
        this.DSW = f4;
    }

    public YFl(DSW dsw, T t2, T t3, Interpolator interpolator, Interpolator interpolator2, float f3, Float f4) {
        this.f62972eT = -3987645.8f;
        this.YoT = -3987645.8f;
        this.f62970GA = 784923401;
        this.pDU = 784923401;
        this.f62969EH = Float.MIN_VALUE;
        this.rkt = Float.MIN_VALUE;
        this.qsH = null;
        this.NjR = null;
        this.f62973nc = dsw;
        this.YFl = t2;
        this.f62971Sg = t3;
        this.f62974tN = null;
        this.AlY = interpolator;
        this.f62976wN = interpolator2;
        this.f62975vc = f3;
        this.DSW = f4;
    }

    protected YFl(DSW dsw, T t2, T t3, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f3, Float f4) {
        this.f62972eT = -3987645.8f;
        this.YoT = -3987645.8f;
        this.f62970GA = 784923401;
        this.pDU = 784923401;
        this.f62969EH = Float.MIN_VALUE;
        this.rkt = Float.MIN_VALUE;
        this.qsH = null;
        this.NjR = null;
        this.f62973nc = dsw;
        this.YFl = t2;
        this.f62971Sg = t3;
        this.f62974tN = interpolator;
        this.AlY = interpolator2;
        this.f62976wN = interpolator3;
        this.f62975vc = f3;
        this.DSW = f4;
    }

    public YFl(T t2) {
        this.f62972eT = -3987645.8f;
        this.YoT = -3987645.8f;
        this.f62970GA = 784923401;
        this.pDU = 784923401;
        this.f62969EH = Float.MIN_VALUE;
        this.rkt = Float.MIN_VALUE;
        this.qsH = null;
        this.NjR = null;
        this.f62973nc = null;
        this.YFl = t2;
        this.f62971Sg = t2;
        this.f62974tN = null;
        this.AlY = null;
        this.f62976wN = null;
        this.f62975vc = Float.MIN_VALUE;
        this.DSW = Float.valueOf(Float.MAX_VALUE);
    }

    private YFl(T t2, T t3) {
        this.f62972eT = -3987645.8f;
        this.YoT = -3987645.8f;
        this.f62970GA = 784923401;
        this.pDU = 784923401;
        this.f62969EH = Float.MIN_VALUE;
        this.rkt = Float.MIN_VALUE;
        this.qsH = null;
        this.NjR = null;
        this.f62973nc = null;
        this.YFl = t2;
        this.f62971Sg = t3;
        this.f62974tN = null;
        this.AlY = null;
        this.f62976wN = null;
        this.f62975vc = Float.MIN_VALUE;
        this.DSW = Float.valueOf(Float.MAX_VALUE);
    }

    public float AlY() {
        if (this.f62973nc == null) {
            return 1.0f;
        }
        if (this.rkt == Float.MIN_VALUE) {
            if (this.DSW == null) {
                this.rkt = 1.0f;
            } else {
                this.rkt = m56154tN() + ((this.DSW.floatValue() - this.f62975vc) / this.f62973nc.m56148lG());
            }
        }
        return this.rkt;
    }

    public float DSW() {
        if (this.YoT == -3987645.8f) {
            this.YoT = ((Float) this.f62971Sg).floatValue();
        }
        return this.YoT;
    }

    public int NjR() {
        if (this.pDU == 784923401) {
            this.pDU = ((Integer) this.f62971Sg).intValue();
        }
        return this.pDU;
    }

    public YFl<T> YFl(T t2, T t3) {
        return new YFl<>(t2, t3);
    }

    public boolean YFl(@FloatRange(from = 0.0d, to = 1.0d) float f3) {
        return f3 >= m56154tN() && f3 < AlY();
    }

    public int qsH() {
        if (this.f62970GA == 784923401) {
            this.f62970GA = ((Integer) this.YFl).intValue();
        }
        return this.f62970GA;
    }

    /* JADX INFO: renamed from: tN */
    public float m56154tN() {
        DSW dsw = this.f62973nc;
        if (dsw == null) {
            return 0.0f;
        }
        if (this.f62969EH == Float.MIN_VALUE) {
            this.f62969EH = (this.f62975vc - dsw.m56152vc()) / this.f62973nc.m56148lG();
        }
        return this.f62969EH;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.YFl + ", endValue=" + this.f62971Sg + ", startFrame=" + this.f62975vc + ", endFrame=" + this.DSW + ", interpolator=" + this.f62974tN + '}';
    }

    /* JADX INFO: renamed from: vc */
    public float m56155vc() {
        if (this.f62972eT == -3987645.8f) {
            this.f62972eT = ((Float) this.YFl).floatValue();
        }
        return this.f62972eT;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m56156wN() {
        return this.f62974tN == null && this.AlY == null && this.f62976wN == null;
    }
}
