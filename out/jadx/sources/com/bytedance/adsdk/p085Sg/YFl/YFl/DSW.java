package com.bytedance.adsdk.p085Sg.YFl.YFl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.C5772wN;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5699Sg;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.C5707tN;
import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5736EH;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DSW implements YFl.InterfaceC28255YFl, InterfaceC5715eT, InterfaceC5722wN {
    private final com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl AlY;
    private final List<InterfaceC5711GA> DSW;

    /* JADX INFO: renamed from: GA */
    private C5707tN f63071GA;
    private final YFl<Integer, Integer> NjR;

    /* JADX INFO: renamed from: Sg */
    private final Path f63072Sg;
    float YFl;
    private YFl<Float, Float> YoT;

    /* JADX INFO: renamed from: eT */
    private final NjR f63073eT;

    /* JADX INFO: renamed from: nc */
    private YFl<ColorFilter, ColorFilter> f63074nc;
    private final YFl<Integer, Integer> qsH;

    /* JADX INFO: renamed from: tN */
    private final Paint f63075tN;

    /* JADX INFO: renamed from: vc */
    private final boolean f63076vc;

    /* JADX INFO: renamed from: wN */
    private final String f63077wN;

    public DSW(NjR njR, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5736EH c5736eh) {
        Path path = new Path();
        this.f63072Sg = path;
        this.f63075tN = new com.bytedance.adsdk.p085Sg.YFl.YFl(1);
        this.DSW = new ArrayList();
        this.AlY = yFl;
        this.f63077wN = c5736eh.YFl();
        this.f63076vc = c5736eh.m56284wN();
        this.f63073eT = njR;
        if (yFl.mo56346nc() != null) {
            YFl<Float, Float> YFl = yFl.mo56346nc().YFl().YFl();
            this.YoT = YFl;
            YFl.YFl(this);
            yFl.YFl(this.YoT);
        }
        if (yFl.mo56345eT() != null) {
            this.f63071GA = new C5707tN(this, yFl, yFl.mo56345eT());
        }
        if (c5736eh.m56282Sg() == null || c5736eh.m56283tN() == null) {
            this.qsH = null;
            this.NjR = null;
            return;
        }
        path.setFillType(c5736eh.AlY());
        YFl<Integer, Integer> YFl2 = c5736eh.m56282Sg().YFl();
        this.qsH = YFl2;
        YFl2.YFl(this);
        yFl.YFl(YFl2);
        YFl<Integer, Integer> YFl3 = c5736eh.m56283tN().YFl();
        this.NjR = YFl3;
        YFl3.YFl(this);
        yFl.YFl(YFl3);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        this.f63073eT.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(Canvas canvas, Matrix matrix, int i3) {
        if (this.f63076vc) {
            return;
        }
        C5772wN.YFl("FillContent#draw");
        this.f63075tN.setColor((C5771wN.YFl((int) ((((i3 / 255.0f) * this.NjR.DSW().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((C5699Sg) this.qsH).NjR() & 16777215));
        YFl<ColorFilter, ColorFilter> yFl = this.f63074nc;
        if (yFl != null) {
            this.f63075tN.setColorFilter(yFl.DSW());
        }
        YFl<Float, Float> yFl2 = this.YoT;
        if (yFl2 != null) {
            float fFloatValue = yFl2.DSW().floatValue();
            if (fFloatValue == 0.0f) {
                this.f63075tN.setMaskFilter(null);
            } else if (fFloatValue != this.YFl) {
                this.f63075tN.setMaskFilter(this.AlY.m56360Sg(fFloatValue));
            }
            this.YFl = fFloatValue;
        }
        C5707tN c5707tN = this.f63071GA;
        if (c5707tN != null) {
            c5707tN.YFl(this.f63075tN);
        }
        this.f63072Sg.reset();
        for (int i4 = 0; i4 < this.DSW.size(); i4++) {
            this.f63072Sg.addPath(this.DSW.get(i4).AlY(), matrix);
        }
        canvas.drawPath(this.f63072Sg, this.f63075tN);
        C5772wN.m56424Sg("FillContent#draw");
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        this.f63072Sg.reset();
        for (int i3 = 0; i3 < this.DSW.size(); i3++) {
            this.f63072Sg.addPath(this.DSW.get(i3).AlY(), matrix);
        }
        this.f63072Sg.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
        for (int i3 = 0; i3 < list2.size(); i3++) {
            InterfaceC5720tN interfaceC5720tN = list2.get(i3);
            if (interfaceC5720tN instanceof InterfaceC5711GA) {
                this.DSW.add((InterfaceC5711GA) interfaceC5720tN);
            }
        }
    }
}
