package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.PointF;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.eT */
/* JADX INFO: loaded from: classes14.dex */
public class C5704eT extends DSW<PointF> {
    private final PointF AlY;

    public C5704eT(List<YFl<PointF>> list) {
        super(list);
        this.AlY = new PointF();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public PointF YFl(YFl<PointF> yFl, float f3) {
        return YFl(yFl, f3, f3, f3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public PointF YFl(YFl<PointF> yFl, float f3, float f4, float f5) {
        PointF pointF;
        PointF pointF2 = yFl.YFl;
        if (pointF2 == null || (pointF = yFl.f62971Sg) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF3 = pointF2;
        PointF pointF4 = pointF;
        if (this.f63042tN != null) {
            yFl.DSW.floatValue();
            AlY();
            qsH();
            throw null;
        }
        PointF pointF5 = this.AlY;
        float f6 = pointF3.x;
        float f7 = f6 + (f4 * (pointF4.x - f6));
        float f8 = pointF3.y;
        pointF5.set(f7, f8 + (f5 * (pointF4.y - f8)));
        return this.AlY;
    }
}
