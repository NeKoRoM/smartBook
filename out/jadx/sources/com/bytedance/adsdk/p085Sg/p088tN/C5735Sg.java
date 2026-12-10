package com.bytedance.adsdk.p085Sg.p088tN;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.ColorInt;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg */
/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class C5735Sg {
    public YFl AlY;
    public float DSW;

    /* JADX INFO: renamed from: GA */
    public PointF f63176GA;

    @ColorInt
    public int NjR;

    /* JADX INFO: renamed from: Sg */
    public String f63177Sg;
    public String YFl;
    public PointF YoT;

    /* JADX INFO: renamed from: eT */
    public boolean f63178eT;

    /* JADX INFO: renamed from: nc */
    public float f63179nc;

    @ColorInt
    public int qsH;

    /* JADX INFO: renamed from: tN */
    public float f63180tN;

    /* JADX INFO: renamed from: vc */
    public float f63181vc;

    /* JADX INFO: renamed from: wN */
    public int f63182wN;

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg$YFl */
    public enum YFl {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C5735Sg() {
    }

    public C5735Sg(String str, String str2, float f3, YFl yFl, int i3, float f4, float f5, @ColorInt int i4, @ColorInt int i5, float f6, boolean z2, PointF pointF, PointF pointF2) {
        YFl(str, str2, f3, yFl, i3, f4, f5, i4, i5, f6, z2, pointF, pointF2);
    }

    public void YFl(String str, String str2, float f3, YFl yFl, int i3, float f4, float f5, @ColorInt int i4, @ColorInt int i5, float f6, boolean z2, PointF pointF, PointF pointF2) {
        this.YFl = str;
        this.f63177Sg = str2;
        this.f63180tN = f3;
        this.AlY = yFl;
        this.f63182wN = i3;
        this.f63181vc = f4;
        this.DSW = f5;
        this.qsH = i4;
        this.NjR = i5;
        this.f63179nc = f6;
        this.f63178eT = z2;
        this.YoT = pointF;
        this.f63176GA = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.YFl.hashCode() * 31) + this.f63177Sg.hashCode()) * 31) + this.f63180tN)) * 31) + this.AlY.ordinal()) * 31) + this.f63182wN;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f63181vc);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.qsH;
    }
}
