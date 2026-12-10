package com.bytedance.adsdk.p085Sg.YFl.YFl;

import com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl;
import com.bytedance.adsdk.p085Sg.p088tN.p089Sg.C5744qO;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class wXo implements YFl.InterfaceC28255YFl, InterfaceC5720tN {
    private final C5744qO.YFl AlY;
    private final YFl<?, Float> DSW;

    /* JADX INFO: renamed from: Sg */
    private final boolean f63138Sg;
    private final String YFl;

    /* JADX INFO: renamed from: tN */
    private final List<YFl.InterfaceC28255YFl> f63139tN = new ArrayList();

    /* JADX INFO: renamed from: vc */
    private final YFl<?, Float> f63140vc;

    /* JADX INFO: renamed from: wN */
    private final YFl<?, Float> f63141wN;

    public wXo(com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl, C5744qO c5744qO) {
        this.YFl = c5744qO.YFl();
        this.f63138Sg = c5744qO.m56314vc();
        this.AlY = c5744qO.m56312Sg();
        YFl<Float, Float> YFl = c5744qO.AlY().YFl();
        this.f63141wN = YFl;
        YFl<Float, Float> YFl2 = c5744qO.m56313tN().YFl();
        this.f63140vc = YFl2;
        YFl<Float, Float> YFl3 = c5744qO.m56315wN().YFl();
        this.DSW = YFl3;
        yFl.YFl(YFl);
        yFl.YFl(YFl2);
        yFl.YFl(YFl3);
        YFl.YFl(this);
        YFl2.YFl(this);
        YFl3.YFl(this);
    }

    public YFl<?, Float> AlY() {
        return this.f63140vc;
    }

    /* JADX INFO: renamed from: Sg */
    C5744qO.YFl m56252Sg() {
        return this.AlY;
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.p087Sg.YFl.InterfaceC28255YFl
    public void YFl() {
        for (int i3 = 0; i3 < this.f63139tN.size(); i3++) {
            this.f63139tN.get(i3).YFl();
        }
    }

    void YFl(YFl.InterfaceC28255YFl interfaceC28255YFl) {
        this.f63139tN.add(interfaceC28255YFl);
    }

    @Override // com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN
    public void YFl(List<InterfaceC5720tN> list, List<InterfaceC5720tN> list2) {
    }

    /* JADX INFO: renamed from: tN */
    public YFl<?, Float> m56253tN() {
        return this.f63141wN;
    }

    /* JADX INFO: renamed from: vc */
    public boolean m56254vc() {
        return this.f63138Sg;
    }

    /* JADX INFO: renamed from: wN */
    public YFl<?, Float> m56255wN() {
        return this.DSW;
    }
}
