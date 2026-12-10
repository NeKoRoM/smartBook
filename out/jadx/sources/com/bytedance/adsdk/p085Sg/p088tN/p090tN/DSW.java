package com.bytedance.adsdk.p085Sg.p088tN.p090tN;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.rkt;
import com.bytedance.adsdk.p085Sg.p092wN.C5788nc;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public class DSW extends YFl {
    private final AlY DSW;
    private final C5759Sg qsH;

    DSW(NjR njR, C5764wN c5764wN, C5759Sg c5759Sg, com.bytedance.adsdk.p085Sg.DSW dsw) {
        super(njR, c5764wN);
        this.qsH = c5759Sg;
        AlY alY = new AlY(njR, this, new rkt("__container", c5764wN.pDU(), false), dsw);
        this.DSW = alY;
        alY.YFl(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo56344Sg(Canvas canvas, Matrix matrix, int i3) {
        super.mo56344Sg(canvas, matrix, i3);
        this.DSW.YFl(canvas, matrix, i3);
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl, com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5722wN
    public void YFl(RectF rectF, Matrix matrix, boolean z2) {
        super.YFl(rectF, matrix, z2);
        this.DSW.YFl(rectF, this.YFl, z2);
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: eT */
    public C5788nc mo56345eT() {
        C5788nc c5788ncMo56345eT = super.mo56345eT();
        return c5788ncMo56345eT != null ? c5788ncMo56345eT : this.qsH.mo56345eT();
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl
    /* JADX INFO: renamed from: nc */
    public YFl mo56346nc() {
        YFl yFlMo56346nc = super.mo56346nc();
        return yFlMo56346nc != null ? yFlMo56346nc : this.qsH.mo56346nc();
    }
}
