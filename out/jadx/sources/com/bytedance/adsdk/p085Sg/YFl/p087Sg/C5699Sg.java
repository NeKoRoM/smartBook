package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5768Sg;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C5699Sg extends DSW<Integer> {
    public C5699Sg(List<YFl<Integer>> list) {
        super(list);
    }

    public int NjR() {
        return m56212tN(m56214tN(), m56216wN());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public Integer YFl(YFl<Integer> yFl, float f3) {
        return Integer.valueOf(m56212tN(yFl, f3));
    }

    /* JADX INFO: renamed from: tN */
    public int m56212tN(YFl<Integer> yFl, float f3) {
        if (yFl.YFl == null || yFl.f62971Sg == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        if (this.f63042tN == null) {
            return C5768Sg.YFl(C5771wN.m56421Sg(f3, 0.0f, 1.0f), yFl.YFl.intValue(), yFl.f62971Sg.intValue());
        }
        yFl.DSW.floatValue();
        AlY();
        qsH();
        throw null;
    }
}
