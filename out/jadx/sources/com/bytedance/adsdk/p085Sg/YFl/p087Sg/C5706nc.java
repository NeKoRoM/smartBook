package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.nc */
/* JADX INFO: loaded from: classes4.dex */
public class C5706nc extends DSW<PointF> {
    private final PointF AlY;
    private NjR DSW;

    /* JADX INFO: renamed from: vc */
    private final PathMeasure f63048vc;

    /* JADX INFO: renamed from: wN */
    private final float[] f63049wN;

    public C5706nc(List<? extends YFl<PointF>> list) {
        super(list);
        this.AlY = new PointF();
        this.f63049wN = new float[2];
        this.f63048vc = new PathMeasure();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public PointF YFl(YFl<PointF> yFl, float f3) {
        NjR njR = (NjR) yFl;
        Path pathM56210Sg = njR.m56210Sg();
        if (pathM56210Sg == null) {
            return yFl.YFl;
        }
        if (this.f63042tN != null) {
            njR.DSW.floatValue();
            AlY();
            qsH();
            throw null;
        }
        if (this.DSW != njR) {
            this.f63048vc.setPath(pathM56210Sg, false);
            this.DSW = njR;
        }
        PathMeasure pathMeasure = this.f63048vc;
        pathMeasure.getPosTan(f3 * pathMeasure.getLength(), this.f63049wN, null);
        PointF pointF = this.AlY;
        float[] fArr = this.f63049wN;
        pointF.set(fArr[0], fArr[1]);
        return this.AlY;
    }
}
