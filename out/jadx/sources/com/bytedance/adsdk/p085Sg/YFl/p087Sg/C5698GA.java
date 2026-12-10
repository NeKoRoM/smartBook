package com.bytedance.adsdk.p085Sg.YFl.p087Sg;

import android.graphics.Path;
import com.bytedance.adsdk.p085Sg.DSW.YFl;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5719qO;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.pDU;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.YFl.Sg.GA */
/* JADX INFO: loaded from: classes12.dex */
public class C5698GA extends YFl<pDU, Path> {
    private final pDU AlY;

    /* JADX INFO: renamed from: vc */
    private List<InterfaceC5719qO> f63037vc;

    /* JADX INFO: renamed from: wN */
    private final Path f63038wN;

    public C5698GA(List<YFl<pDU>> list) {
        super(list);
        this.AlY = new pDU();
        this.f63038wN = new Path();
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl
    /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
    public Path YFl(YFl<pDU> yFl, float f3) {
        this.AlY.YFl(yFl.YFl, yFl.f62971Sg, f3);
        pDU pduYFl = this.AlY;
        List<InterfaceC5719qO> list = this.f63037vc;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                pduYFl = this.f63037vc.get(size).YFl(pduYFl);
            }
        }
        C5771wN.YFl(pduYFl, this.f63038wN);
        return this.f63038wN;
    }

    public void YFl(List<InterfaceC5719qO> list) {
        this.f63037vc = list;
    }
}
