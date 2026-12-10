package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.AlY;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C5709wN extends DSW<AlY> {
    private final AlY AlY;

    public C5709wN(List<YFl<AlY>> list) {
        super(list);
        AlY alY = list.get(0).YFl;
        int iM56281tN = alY != null ? alY.m56281tN() : 0;
        this.AlY = new AlY(new float[iM56281tN], new int[iM56281tN]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public AlY YFl(YFl<AlY> yFl, float f3) {
        this.AlY.YFl(yFl.YFl, yFl.f62971Sg, f3);
        return this.AlY;
    }
}
