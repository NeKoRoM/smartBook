package com.bytedance.adsdk.p085Sg.p088tN.p089Sg;

import android.graphics.Path;
import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.NjR;
import com.bytedance.adsdk.p085Sg.YFl.YFl.InterfaceC5720tN;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.AlY;
import com.bytedance.adsdk.p085Sg.p088tN.YFl.YFl;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.Sg.EH */
/* JADX INFO: loaded from: classes3.dex */
public class C5736EH implements InterfaceC5745tN {
    private final YFl AlY;

    /* JADX INFO: renamed from: Sg */
    private final Path.FillType f63188Sg;
    private final boolean YFl;

    /* JADX INFO: renamed from: tN */
    private final String f63189tN;

    /* JADX INFO: renamed from: vc */
    private final boolean f63190vc;

    /* JADX INFO: renamed from: wN */
    private final AlY f63191wN;

    public C5736EH(String str, boolean z2, Path.FillType fillType, YFl yFl, AlY alY, boolean z3) {
        this.f63189tN = str;
        this.YFl = z2;
        this.f63188Sg = fillType;
        this.AlY = yFl;
        this.f63191wN = alY;
        this.f63190vc = z3;
    }

    public Path.FillType AlY() {
        return this.f63188Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m56282Sg() {
        return this.AlY;
    }

    @Override // com.bytedance.adsdk.p085Sg.p088tN.p089Sg.InterfaceC5745tN
    public InterfaceC5720tN YFl(NjR njR, DSW dsw, com.bytedance.adsdk.p085Sg.p088tN.p090tN.YFl yFl) {
        return new com.bytedance.adsdk.p085Sg.YFl.YFl.DSW(njR, yFl, this);
    }

    public String YFl() {
        return this.f63189tN;
    }

    /* JADX INFO: renamed from: tN */
    public AlY m56283tN() {
        return this.f63191wN;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.YFl + '}';
    }

    /* JADX INFO: renamed from: wN */
    public boolean m56284wN() {
        return this.f63190vc;
    }
}
