package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public class AlY extends DSW<Float> {
    public AlY(List<YFl<Float>> list) {
        super(list);
    }

    public float NjR() {
        return m56207tN(m56214tN(), m56216wN());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public Float YFl(YFl<Float> yFl, float f3) {
        return Float.valueOf(m56207tN(yFl, f3));
    }

    /* JADX INFO: renamed from: tN */
    float m56207tN(YFl<Float> yFl, float f3) {
        if (yFl.YFl == null || yFl.f62971Sg == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.f63042tN == null) {
            return C5771wN.YFl(yFl.m56155vc(), yFl.DSW(), f3);
        }
        yFl.DSW.floatValue();
        AlY();
        qsH();
        throw null;
    }
}
