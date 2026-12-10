package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.AlY;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class rkt implements InterfaceC5745tN {

    /* JADX INFO: renamed from: Sg */
    private final List<InterfaceC5745tN> f63241Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final boolean f63242tN;

    public rkt(String str, List<InterfaceC5745tN> list, boolean z2) {
        this.YFl = str;
        this.f63241Sg = list;
        this.f63242tN = z2;
    }

    /* JADX INFO: renamed from: Sg */
    public List<InterfaceC5745tN> m56318Sg() {
        return this.f63241Sg;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, YFl yFl) {
        return new AlY(njR, yFl, this, dsw);
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public boolean m56319tN() {
        return this.f63242tN;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.YFl + "' Shapes: " + Arrays.toString(this.f63241Sg.toArray()) + '}';
    }
}
