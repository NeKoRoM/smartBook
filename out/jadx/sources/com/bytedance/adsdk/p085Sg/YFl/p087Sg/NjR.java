package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5770vc;

/* JADX INFO: loaded from: classes3.dex */
public class NjR extends YFl<PointF> {

    /* JADX INFO: renamed from: eT */
    private final YFl<PointF> f63039eT;

    /* JADX INFO: renamed from: nc */
    private Path f63040nc;

    public NjR(DSW dsw, YFl<PointF> yFl) {
        super(dsw, yFl.YFl, yFl.f62971Sg, yFl.f62974tN, yFl.AlY, yFl.f62976wN, yFl.f62975vc, yFl.DSW);
        this.f63039eT = yFl;
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    Path m56210Sg() {
        return this.f63040nc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void YFl() {
        T t2;
        T t3;
        T t4 = this.f62971Sg;
        boolean z2 = (t4 == 0 || (t3 = this.YFl) == 0 || !((PointF) t3).equals(((PointF) t4).x, ((PointF) t4).y)) ? false : true;
        T t5 = this.YFl;
        if (t5 == 0 || (t2 = this.f62971Sg) == 0 || z2) {
            return;
        }
        YFl<PointF> yFl = this.f63039eT;
        this.f63040nc = C5770vc.YFl((PointF) t5, (PointF) t2, yFl.qsH, yFl.NjR);
    }
}
