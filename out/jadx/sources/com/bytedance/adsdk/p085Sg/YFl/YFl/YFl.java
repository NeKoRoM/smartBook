package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5707tN;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5708vc;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.C5749Sg;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5744qO;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class YFl implements com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl, InterfaceC5715eT, InterfaceC5722wN {

    /* JADX INFO: renamed from: EH */
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<ColorFilter, ColorFilter> f63093EH;

    /* JADX INFO: renamed from: GA */
    private final List<com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Float>> f63094GA;

    /* JADX INFO: renamed from: Sg */
    final Paint f63095Sg;
    protected final com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl YFl;
    private final com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Integer> YoT;

    /* JADX INFO: renamed from: eT */
    private final com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Float> f63096eT;

    /* JADX INFO: renamed from: lG */
    private C5707tN f63097lG;

    /* JADX INFO: renamed from: nc */
    private final float[] f63098nc;
    private final com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Float> pDU;
    private final NjR qsH;
    private com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> rkt;

    /* JADX INFO: renamed from: tN */
    float f63099tN;
    private final PathMeasure AlY = new PathMeasure();

    /* JADX INFO: renamed from: wN */
    private final Path f63101wN = new Path();

    /* JADX INFO: renamed from: vc */
    private final Path f63100vc = new Path();
    private final RectF DSW = new RectF();
    private final List<C28256YFl> NjR = new ArrayList();

    /* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.YFl.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C28256YFl {

        /* JADX INFO: renamed from: Sg */
        private final wXo f63102Sg;
        private final List<InterfaceC5711GA> YFl;

        private C28256YFl(wXo wxo) {
            this.YFl = new ArrayList();
            this.f63102Sg = wxo;
        }
    }

    YFl(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, Paint.Cap cap, Paint.Join join, float f3, AlY alY, C5749Sg c5749Sg, List<C5749Sg> list, C5749Sg c5749Sg2) {
        com.bytedance.adsdk.p085Sg.YFl.YFl yFl2 = new com.bytedance.adsdk.p085Sg.YFl.YFl(1);
        this.f63095Sg = yFl2;
        this.f63099tN = 0.0f;
        this.qsH = njR;
        this.YFl = yFl;
        yFl2.setStyle(Paint.Style.STROKE);
        yFl2.setStrokeCap(cap);
        yFl2.setStrokeJoin(join);
        yFl2.setStrokeMiter(f3);
        this.YoT = alY.YFl();
        this.f63096eT = c5749Sg.YFl();
        if (c5749Sg2 == null) {
            this.pDU = null;
        } else {
            this.pDU = c5749Sg2.YFl();
        }
        this.f63094GA = new ArrayList(list.size());
        this.f63098nc = new float[list.size()];
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.f63094GA.add(list.get(i3).YFl());
        }
        yFl.YFl(this.YoT);
        yFl.YFl(this.f63096eT);
        for (int i4 = 0; i4 < this.f63094GA.size(); i4++) {
            yFl.YFl(this.f63094GA.get(i4));
        }
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Float> yFl3 = this.pDU;
        if (yFl3 != null) {
            yFl.YFl(yFl3);
        }
        this.YoT.YFl(this);
        this.f63096eT.YFl(this);
        for (int i5 = 0; i5 < list.size(); i5++) {
            this.f63094GA.get(i5).YFl(this);
        }
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Float> yFl4 = this.pDU;
        if (yFl4 != null) {
            yFl4.YFl(this);
        }
        if (yFl.mo56346nc() != null) {
            com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> YFl = yFl.mo56346nc().YFl().YFl();
            this.rkt = YFl;
            YFl.YFl(this);
            yFl.YFl(this.rkt);
        }
        if (yFl.mo56345eT() != null) {
            this.f63097lG = new C5707tN(this, yFl, yFl.mo56345eT());
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0113  */
    private void YFl(Canvas canvas, C28256YFl c28256YFl, Matrix matrix) {
        float f3;
        float f4;
        float fMin;
        C5772wN.YFl("StrokeContent#applyTrimPath");
        if (c28256YFl.f63102Sg == null) {
            C5772wN.m56424Sg("StrokeContent#applyTrimPath");
            return;
        }
        this.f63101wN.reset();
        for (int size = c28256YFl.YFl.size() - 1; size >= 0; size--) {
            this.f63101wN.addPath(((InterfaceC5711GA) c28256YFl.YFl.get(size)).AlY(), matrix);
        }
        float fFloatValue = c28256YFl.f63102Sg.m56253tN().DSW().floatValue() / 100.0f;
        float fFloatValue2 = c28256YFl.f63102Sg.AlY().DSW().floatValue() / 100.0f;
        float fFloatValue3 = c28256YFl.f63102Sg.m56255wN().DSW().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f63101wN, this.f63095Sg);
            C5772wN.m56424Sg("StrokeContent#applyTrimPath");
            return;
        }
        this.AlY.setPath(this.f63101wN, false);
        float length = this.AlY.getLength();
        while (this.AlY.nextContour()) {
            length += this.AlY.getLength();
        }
        float f5 = fFloatValue3 * length;
        float f6 = (fFloatValue * length) + f5;
        float fMin2 = Math.min((fFloatValue2 * length) + f5, (f6 + length) - 1.0f);
        float f7 = 0.0f;
        for (int size2 = c28256YFl.YFl.size() - 1; size2 >= 0; size2--) {
            this.f63100vc.set(((InterfaceC5711GA) c28256YFl.YFl.get(size2)).AlY());
            this.f63100vc.transform(matrix);
            this.AlY.setPath(this.f63100vc, false);
            float length2 = this.AlY.getLength();
            if (fMin2 > length) {
                float f8 = fMin2 - length;
                if (f8 >= f7 + length2 || f7 >= f8) {
                    f3 = f7 + length2;
                    if (f3 < f6 && f7 <= fMin2) {
                        if (f3 > fMin2 || f6 >= f7) {
                            f4 = f6 < f7 ? 0.0f : (f6 - f7) / length2;
                            fMin = fMin2 > f3 ? 1.0f : (fMin2 - f7) / length2;
                        } else {
                            canvas.drawPath(this.f63100vc, this.f63095Sg);
                        }
                    }
                } else {
                    f4 = f6 > length ? (f6 - length) / length2 : 0.0f;
                    fMin = Math.min(f8 / length2, 1.0f);
                }
                C5770vc.YFl(this.f63100vc, f4, fMin, 0.0f);
                canvas.drawPath(this.f63100vc, this.f63095Sg);
            } else {
                f3 = f7 + length2;
                if (f3 < f6) {
                }
            }
            f7 += length2;
        }
        C5772wN.m56424Sg("StrokeContent#applyTrimPath");
    }

    private void YFl(Matrix matrix) {
        C5772wN.YFl("StrokeContent#applyDashPattern");
        if (this.f63094GA.isEmpty()) {
            C5772wN.m56424Sg("StrokeContent#applyDashPattern");
            return;
        }
        float fYFl = C5770vc.YFl(matrix);
        for (int i3 = 0; i3 < this.f63094GA.size(); i3++) {
            this.f63098nc[i3] = this.f63094GA.get(i3).DSW().floatValue();
            if (i3 % 2 == 0) {
                float[] fArr = this.f63098nc;
                if (fArr[i3] < 1.0f) {
                    fArr[i3] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f63098nc;
                if (fArr2[i3] < 0.1f) {
                    fArr2[i3] = 0.1f;
                }
            }
            float[] fArr3 = this.f63098nc;
            fArr3[i3] = fArr3[i3] * fYFl;
        }
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<?, Float> yFl = this.pDU;
        this.f63095Sg.setPathEffect(new DashPathEffect(this.f63098nc, yFl == null ? 0.0f : fYFl * yFl.DSW().floatValue()));
        C5772wN.m56424Sg("StrokeContent#applyDashPattern");
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        this.qsH.invalidateSelf();
    }

    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        C5772wN.YFl("StrokeContent#draw");
        if (C5770vc.m56420Sg(matrix)) {
            C5772wN.m56424Sg("StrokeContent#draw");
            return;
        }
        this.f63095Sg.setAlpha(C5771wN.YFl((int) ((((i3 / 255.0f) * ((C5708vc) this.YoT).NjR()) / 100.0f) * 255.0f), 0, 255));
        this.f63095Sg.setStrokeWidth(((com.bytedance.adsdk.p085Sg.YFl.p087Sg.AlY) this.f63096eT).NjR() * C5770vc.YFl(matrix));
        if (this.f63095Sg.getStrokeWidth() <= 0.0f) {
            C5772wN.m56424Sg("StrokeContent#draw");
            return;
        }
        YFl(matrix);
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<ColorFilter, ColorFilter> yFl = this.f63093EH;
        if (yFl != null) {
            this.f63095Sg.setColorFilter(yFl.DSW());
        }
        com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl<Float, Float> yFl2 = this.rkt;
        if (yFl2 != null) {
            float fFloatValue = yFl2.DSW().floatValue();
            if (fFloatValue == 0.0f) {
                this.f63095Sg.setMaskFilter(null);
            } else if (fFloatValue != this.f63099tN) {
                this.f63095Sg.setMaskFilter(this.YFl.m56360Sg(fFloatValue));
            }
            this.f63099tN = fFloatValue;
        }
        C5707tN c5707tN = this.f63097lG;
        if (c5707tN != null) {
            c5707tN.YFl(this.f63095Sg);
        }
        for (int i4 = 0; i4 < this.NjR.size(); i4++) {
            C28256YFl c28256YFl = this.NjR.get(i4);
            if (c28256YFl.f63102Sg != null) {
                YFl(canvas, c28256YFl, matrix);
            } else {
                C5772wN.YFl("StrokeContent#buildPath");
                this.f63101wN.reset();
                for (int size = c28256YFl.YFl.size() - 1; size >= 0; size--) {
                    this.f63101wN.addPath(((InterfaceC5711GA) c28256YFl.YFl.get(size)).AlY(), matrix);
                }
                C5772wN.m56424Sg("StrokeContent#buildPath");
                C5772wN.YFl("StrokeContent#drawPath");
                canvas.drawPath(this.f63101wN, this.f63095Sg);
                C5772wN.m56424Sg("StrokeContent#drawPath");
            }
        }
        C5772wN.m56424Sg("StrokeContent#draw");
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        C5772wN.YFl("StrokeContent#getBounds");
        this.f63101wN.reset();
        for (int i3 = 0; i3 < this.NjR.size(); i3++) {
            C28256YFl c28256YFl = this.NjR.get(i3);
            for (int i4 = 0; i4 < c28256YFl.YFl.size(); i4++) {
                this.f63101wN.addPath(((InterfaceC5711GA) c28256YFl.YFl.get(i4)).AlY(), matrix);
            }
        }
        this.f63101wN.computeBounds(this.DSW, false);
        float fNjR = ((com.bytedance.adsdk.p085Sg.YFl.p087Sg.AlY) this.f63096eT).NjR();
        RectF rectF2 = this.DSW;
        float f3 = fNjR / 2.0f;
        rectF2.set(rectF2.left - f3, rectF2.top - f3, rectF2.right + f3, rectF2.bottom + f3);
        rectF.set(this.DSW);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        C5772wN.m56424Sg("StrokeContent#getBounds");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        wXo wxo = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC5720tN interfaceC5720tN = list.get(size);
            if (interfaceC5720tN instanceof wXo) {
                wXo wxo2 = (wXo) interfaceC5720tN;
                if (wxo2.m56252Sg() == C5744qO.YFl.INDIVIDUALLY) {
                    wxo = wxo2;
                }
            }
        }
        if (wxo != null) {
            wxo.YFl(this);
        }
        C28256YFl c28256YFl = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC5720tN interfaceC5720tN2 = list2.get(size2);
            if (interfaceC5720tN2 instanceof wXo) {
                wXo wxo3 = (wXo) interfaceC5720tN2;
                if (wxo3.m56252Sg() == C5744qO.YFl.INDIVIDUALLY) {
                    if (c28256YFl != null) {
                        this.NjR.add(c28256YFl);
                    }
                    c28256YFl = new C28256YFl(wxo3);
                    wxo3.YFl(this);
                } else if (!(interfaceC5720tN2 instanceof InterfaceC5711GA)) {
                    if (c28256YFl == null) {
                        c28256YFl = new C28256YFl(wxo);
                    }
                    c28256YFl.YFl.add((InterfaceC5711GA) interfaceC5720tN2);
                }
            } else if (!(interfaceC5720tN2 instanceof InterfaceC5711GA)) {
                if (c28256YFl == null) {
                    c28256YFl = new C28256YFl(wxo);
                }
                c28256YFl.YFl.add((InterfaceC5711GA) interfaceC5720tN2);
            }
        }
        if (c28256YFl != null) {
            this.NjR.add(c28256YFl);
        }
    }
}
