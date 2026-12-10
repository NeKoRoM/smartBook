package com.bytedance.adsdk.p085Sg.p088tN;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private final PointF f63255Sg;
    private final PointF YFl;

    /* JADX INFO: renamed from: tN */
    private final PointF f63256tN;

    public YFl() {
        this.YFl = new PointF();
        this.f63255Sg = new PointF();
        this.f63256tN = new PointF();
    }

    public YFl(PointF pointF, PointF pointF2, PointF pointF3) {
        this.YFl = pointF;
        this.f63255Sg = pointF2;
        this.f63256tN = pointF3;
    }

    /* JADX INFO: renamed from: Sg */
    public PointF m56331Sg() {
        return this.f63255Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m56332Sg(float f3, float f4) {
        this.f63255Sg.set(f3, f4);
    }

    public PointF YFl() {
        return this.YFl;
    }

    public void YFl(float f3, float f4) {
        this.YFl.set(f3, f4);
    }

    /* JADX INFO: renamed from: tN */
    public PointF m56333tN() {
        return this.f63256tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m56334tN(float f3, float f4) {
        this.f63256tN.set(f3, f4);
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f63256tN.x), Float.valueOf(this.f63256tN.y), Float.valueOf(this.YFl.x), Float.valueOf(this.YFl.y), Float.valueOf(this.f63255Sg.x), Float.valueOf(this.f63255Sg.y));
    }
}
