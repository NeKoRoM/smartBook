package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.vc */
/* JADX INFO: loaded from: classes11.dex */
public class C5708vc extends DSW<Integer> {
    public C5708vc(List<YFl<Integer>> list) {
        super(list);
    }

    public int NjR() {
        return m56233tN(m56214tN(), m56216wN());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public Integer YFl(YFl<Integer> yFl, float f3) {
        return Integer.valueOf(m56233tN(yFl, f3));
    }

    /* JADX INFO: renamed from: tN */
    int m56233tN(YFl<Integer> yFl, float f3) {
        if (yFl.YFl == null || yFl.f62971Sg == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.f63042tN == null) {
            return C5771wN.YFl(yFl.qsH(), yFl.NjR(), f3);
        }
        yFl.DSW.floatValue();
        AlY();
        qsH();
        throw null;
    }
}
