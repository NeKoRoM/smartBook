package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import com.bytedance.adsdk.p085Sg.DSW.C5676tN;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class YoT extends DSW<C5676tN> {
    private final C5676tN AlY;

    public YoT(List<YFl<C5676tN>> list) {
        super(list);
        this.AlY = new C5676tN();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public C5676tN YFl(YFl<C5676tN> yFl, float f3) {
        C5676tN c5676tN;
        C5676tN c5676tN2 = yFl.YFl;
        if (c5676tN2 == null || (c5676tN = yFl.f62971Sg) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C5676tN c5676tN3 = c5676tN2;
        C5676tN c5676tN4 = c5676tN;
        if (this.f63042tN == null) {
            this.AlY.YFl(C5771wN.YFl(c5676tN3.YFl(), c5676tN4.YFl(), f3), C5771wN.YFl(c5676tN3.m56157Sg(), c5676tN4.m56157Sg(), f3));
            return this.AlY;
        }
        yFl.DSW.floatValue();
        AlY();
        qsH();
        throw null;
    }
}
